package ar.psa.finanzas.bdd;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.client.ProyectoImplementaciones;
import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.jdbc.core.JdbcTemplate;

public class ConfiguracionSteps {

    private static final String RUTA = "/api/proyectos/{codigo}/configuracion";

    @Autowired
    private TestRestTemplate http;

    @Autowired
    private ImplementacionesClient implementaciones;

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private Respuesta respuesta;

    @Before
    public void vaciarConfiguraciones() {
        jdbc.update("DELETE FROM configuracion_cobro");
    }

    @Dado("que Implementaciones tiene el proyecto {string}")
    public void existeElProyecto(String codigo) {
        when(implementaciones.proyecto(codigo))
                .thenReturn(Optional.of(new ProyectoImplementaciones(codigo, "Alta", "Por hora")));
    }

    @Cuando("configuro el proyecto {string} como {string}")
    public void configurar(String codigo, String modalidad) {
        respuesta.guardar(http.exchange(RUTA, HttpMethod.PUT,
                new HttpEntity<>(Map.of("modalidad", modalidad)), JsonNode.class, codigo));
    }

    @Entonces("el proyecto {string} figura con markup {int}")
    public void figuraConMarkup(String codigo, int markup) {
        JsonNode configuracion = http.getForObject(RUTA, JsonNode.class, codigo);
        assertThat(configuracion.path("markup").decimalValue())
                .isEqualByComparingTo(BigDecimal.valueOf(markup));
    }
}
