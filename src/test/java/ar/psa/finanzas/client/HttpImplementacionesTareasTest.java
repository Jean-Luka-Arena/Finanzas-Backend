package ar.psa.finanzas.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import ar.psa.finanzas.domain.exception.ImplementacionesNoDisponibleException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class HttpImplementacionesTareasTest {

    private static final String URL = "http://impl/api/proyectos/P-1/tareas";

    private MockRestServiceServer servidor;
    private HttpImplementacionesClient cliente;

    @BeforeEach
    void preparar() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://impl");
        servidor = MockRestServiceServer.bindTo(builder).build();
        cliente = new HttpImplementacionesClient(builder.build());
    }

    @Test
    void leeLasTareasAunqueNoVengaElCostoAplicado() {
        servidor.expect(requestTo(URL)).andRespond(withSuccess(
                "[{\"codigo\":\"T-1\",\"empleadoLegajo\":\"L-1\",\"estado\":\"EN_CURSO\",\"tiempoReal\":10}]",
                MediaType.APPLICATION_JSON));

        assertThat(cliente.tareas("P-1")).singleElement().satisfies(t -> {
            assertThat(t.tiempoReal()).isEqualByComparingTo("10");
            assertThat(t.costoHoraAplicado()).isNull();
        });
    }

    @Test
    void avisaSiImplementacionesFalla() {
        servidor.expect(requestTo(URL)).andRespond(withServerError());

        assertThatThrownBy(() -> cliente.tareas("P-1"))
                .isInstanceOf(ImplementacionesNoDisponibleException.class);
    }
}
