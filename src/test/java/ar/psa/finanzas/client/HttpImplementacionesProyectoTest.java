package ar.psa.finanzas.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withResourceNotFound;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import ar.psa.finanzas.domain.exception.ImplementacionesNoDisponibleException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class HttpImplementacionesProyectoTest {

    private MockRestServiceServer servidor;
    private HttpImplementacionesClient cliente;

    @BeforeEach
    void preparar() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://impl");
        servidor = MockRestServiceServer.bindTo(builder).build();
        cliente = new HttpImplementacionesClient(builder.build());
    }

    @Test
    void leeUnProyecto() {
        servidor.expect(requestTo("http://impl/api/proyectos/P-1")).andRespond(withSuccess(
                "{\"codigo\":\"P-1\",\"nombre\":\"Alta\",\"modalidadCobro\":\"Por hora\",\"tareas\":[]}",
                MediaType.APPLICATION_JSON));

        assertThat(cliente.proyecto("P-1")).get()
                .extracting(ProyectoImplementaciones::nombre).isEqualTo("Alta");
    }

    @Test
    void devuelveVacioSiNoExiste() {
        servidor.expect(requestTo("http://impl/api/proyectos/P-9")).andRespond(withResourceNotFound());

        assertThat(cliente.proyecto("P-9")).isEmpty();
    }

    @Test
    void avisaSiImplementacionesFalla() {
        servidor.expect(requestTo("http://impl/api/proyectos/P-1")).andRespond(withServerError());

        assertThatThrownBy(() -> cliente.proyecto("P-1"))
                .isInstanceOf(ImplementacionesNoDisponibleException.class);
    }
}
