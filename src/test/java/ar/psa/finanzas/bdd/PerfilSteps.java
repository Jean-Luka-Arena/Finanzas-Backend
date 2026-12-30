package ar.psa.finanzas.bdd;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;

public class PerfilSteps {

    @Autowired
    private TestRestTemplate http;

    @Autowired
    private JdbcTemplate jdbc;

    private ResponseEntity<JsonNode> respuesta;

    @Before
    public void vaciarBase() {
        jdbc.update("DELETE FROM perfil");
    }

    @Dado("que existe el perfil {string} con tarifa {int}")
    public void existeElPerfil(String nombre, int tarifa) {
        crear(nombre, tarifa);
        assertThat(respuesta.getStatusCode().value()).isEqualTo(201);
    }

    @Cuando("creo el perfil {string} con tarifa {int}")
    public void crear(String nombre, int tarifa) {
        respuesta = http.postForEntity("/api/perfiles",
                Map.of("nombre", nombre, "tarifaHora", tarifa), JsonNode.class);
    }

    @Entonces("la respuesta tiene estado {int}")
    public void tieneEstado(int estado) {
        assertThat(respuesta.getStatusCode().value()).isEqualTo(estado);
    }

    @Entonces("el perfil {string} figura con tarifa {int}")
    public void figuraConTarifa(String nombre, int tarifa) {
        JsonNode perfiles = http.getForObject("/api/perfiles", JsonNode.class);
        assertThat(perfiles).anySatisfy(p -> {
            assertThat(p.get("nombre").asText()).isEqualTo(nombre);
            assertThat(p.get("tarifaHora").decimalValue()).isEqualByComparingTo(BigDecimal.valueOf(tarifa));
        });
    }
}
