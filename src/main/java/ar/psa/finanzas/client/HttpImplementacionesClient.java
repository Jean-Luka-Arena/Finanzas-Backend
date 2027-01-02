package ar.psa.finanzas.client;

import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Pendiente: implementación de HU-02. */
@Component
public class HttpImplementacionesClient implements ImplementacionesClient {

    private final RestClient http;

    public HttpImplementacionesClient(RestClient implementacionesRestClient) {
        this.http = implementacionesRestClient;
    }

    @Override
    public List<EmpleadoImplementaciones> empleados() {
        throw new UnsupportedOperationException("HU-02 pendiente");
    }
}
