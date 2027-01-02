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

class HttpImplementacionesClientTest {

    private MockRestServiceServer servidor;
    private HttpImplementacionesClient cliente;

    @BeforeEach
    void preparar() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://impl");
        servidor = MockRestServiceServer.bindTo(builder).build();
        cliente = new HttpImplementacionesClient(builder.build());
    }

    @Test
    void leeLosEmpleadosIgnorandoCamposDesconocidos() {
        servidor.expect(requestTo("http://impl/api/empleados")).andRespond(withSuccess(
                "[{\"legajo\":\"L-1\",\"nombre\":\"Ana\",\"costoHora\":25,\"otro\":true}]",
                MediaType.APPLICATION_JSON));

        assertThat(cliente.empleados()).singleElement().satisfies(e -> {
            assertThat(e.legajo()).isEqualTo("L-1");
            assertThat(e.nombre()).isEqualTo("Ana");
            assertThat(e.costoHora()).isEqualByComparingTo("25");
        });
    }

    @Test
    void avisaSiImplementacionesFalla() {
        servidor.expect(requestTo("http://impl/api/empleados")).andRespond(withServerError());

        assertThatThrownBy(() -> cliente.empleados())
                .isInstanceOf(ImplementacionesNoDisponibleException.class);
    }
}
