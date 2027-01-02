package ar.psa.finanzas.bdd;

import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.spring.ScenarioScope;
import org.springframework.http.ResponseEntity;

/** Última respuesta HTTP del escenario, compartida entre clases de steps. */
@ScenarioScope
public class Respuesta {

    private ResponseEntity<JsonNode> ultima;

    public void guardar(ResponseEntity<JsonNode> respuesta) {
        this.ultima = respuesta;
    }

    public int estado() {
        return ultima.getStatusCode().value();
    }

    public String codigoDeError() {
        return ultima.getBody() == null ? "" : ultima.getBody().path("codigo").asText();
    }
}
