package ar.psa.finanzas.client;

import ar.psa.finanzas.domain.exception.ImplementacionesNoDisponibleException;
import java.util.List;
import java.util.Optional;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class HttpImplementacionesClient implements ImplementacionesClient {

    private final RestClient http;

    public HttpImplementacionesClient(RestClient implementacionesRestClient) {
        this.http = implementacionesRestClient;
    }

    @Override
    public List<EmpleadoImplementaciones> empleados() {
        try {
            List<EmpleadoImplementaciones> empleados = http.get()
                    .uri("/api/empleados")
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<EmpleadoImplementaciones>>() {
                    });
            return empleados == null ? List.of() : empleados;
        } catch (RestClientException e) {
            throw new ImplementacionesNoDisponibleException("Implementaciones no está disponible");
        }
    }

    @Override
    public Optional<ProyectoImplementaciones> proyecto(String codigo) {
        try {
            return Optional.ofNullable(http.get()
                    .uri("/api/proyectos/{codigo}", codigo)
                    .retrieve()
                    .body(ProyectoImplementaciones.class));
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        } catch (RestClientException e) {
            throw new ImplementacionesNoDisponibleException("Implementaciones no está disponible");
        }
    }

    @Override
    public List<TareaImplementaciones> tareas(String codigoProyecto) {
        try {
            List<TareaImplementaciones> tareas = http.get()
                    .uri("/api/proyectos/{codigo}/tareas", codigoProyecto)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<TareaImplementaciones>>() {
                    });
            return tareas == null ? List.of() : tareas;
        } catch (RestClientException e) {
            throw new ImplementacionesNoDisponibleException("Implementaciones no está disponible");
        }
    }
}
