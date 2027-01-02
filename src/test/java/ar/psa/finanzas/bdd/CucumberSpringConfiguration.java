package ar.psa.finanzas.bdd;

import ar.psa.finanzas.client.ImplementacionesClient;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
@Import(Respuesta.class)
public class CucumberSpringConfiguration {

    @MockBean
    private ImplementacionesClient implementaciones;
}
