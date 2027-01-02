package ar.psa.finanzas.bdd;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.client.TareaImplementaciones;
import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;

public class ResumenSteps {

    @Autowired
    private TestRestTemplate http;

    @Autowired
    private ImplementacionesClient implementaciones;

    @Autowired
    private Respuesta respuesta;

    private JsonNode resumen;

    @Dado("que el proyecto {string} tiene una tarea de {int} horas a cargo de {string}")
    public void tieneUnaTarea(String proyecto, int horas, String legajo) {
        when(implementaciones.tareas(proyecto)).thenReturn(List.of(
                new TareaImplementaciones("T-1", legajo, "EN_CURSO", BigDecimal.valueOf(horas), null)));
    }

    @Cuando("consulto el resumen de {string}")
    public void consultar(String proyecto) {
        var resultado = http.getForEntity("/api/proyectos/{codigo}/resumen", JsonNode.class, proyecto);
        resumen = resultado.getBody();
        respuesta.guardar(resultado);
    }

    @Entonces("el resumen indica costo {int} y facturable {int}")
    public void indica(int costo, int facturable) {
        assertThat(resumen.path("costo").decimalValue()).isEqualByComparingTo(BigDecimal.valueOf(costo));
        assertThat(resumen.path("facturable").decimalValue())
                .isEqualByComparingTo(BigDecimal.valueOf(facturable));
    }
}
