package ar.psa.finanzas.bdd;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.EmpleadoImplementaciones;
import ar.psa.finanzas.client.ImplementacionesClient;
import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

public class EmpleadoSteps {

    @Autowired
    private TestRestTemplate http;

    @Autowired
    private ImplementacionesClient implementaciones;

    @Autowired
    private Respuesta respuesta;

    @Dado("que Implementaciones tiene al empleado {string} llamado {string}")
    public void existeElEmpleado(String legajo, String nombre) {
        when(implementaciones.empleados()).thenReturn(
                List.of(new EmpleadoImplementaciones(legajo, nombre, new BigDecimal("25"))));
    }

    @Cuando("asigno el perfil {string} al legajo {string}")
    public void asignar(String perfil, String legajo) {
        Long id = null;
        for (JsonNode p : http.getForObject("/api/perfiles", JsonNode.class)) {
            if (p.get("nombre").asText().equals(perfil)) {
                id = p.get("id").asLong();
            }
        }
        respuesta.guardar(http.exchange("/api/empleados/{legajo}/perfil", HttpMethod.PUT,
                new HttpEntity<>(Map.of("perfilId", id)), JsonNode.class, legajo));
    }

    @Entonces("el empleado {string} figura con el perfil {string}")
    public void figuraConPerfil(String legajo, String perfil) {
        assertThat(http.getForObject("/api/empleados", JsonNode.class)).anySatisfy(e -> {
            assertThat(e.get("legajo").asText()).isEqualTo(legajo);
            assertThat(e.path("perfil").path("nombre").asText()).isEqualTo(perfil);
        });
    }

    @Entonces("el código de error es {string}")
    public void tieneCodigoDeError(String codigo) {
        assertThat(respuesta.codigoDeError()).isEqualTo(codigo);
    }
}
