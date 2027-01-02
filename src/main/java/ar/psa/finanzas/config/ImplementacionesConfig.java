package ar.psa.finanzas.config;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class ImplementacionesConfig {

    @Bean
    public RestClient implementacionesRestClient(
            @Value("${implementaciones.url:https://implementaciones-backend.onrender.com}") String url) {
        SimpleClientHttpRequestFactory fabrica = new SimpleClientHttpRequestFactory();
        fabrica.setConnectTimeout(Duration.ofSeconds(60));
        fabrica.setReadTimeout(Duration.ofSeconds(60));
        return RestClient.builder().baseUrl(url).requestFactory(fabrica).build();
    }
}
