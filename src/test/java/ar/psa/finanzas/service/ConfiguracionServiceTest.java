package ar.psa.finanzas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.client.ProyectoImplementaciones;
import ar.psa.finanzas.domain.Modalidad;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
@AutoConfigureTestDatabase
class ConfiguracionServiceTest {

    @Autowired
    private ConfiguracionService service;

    @Autowired
    private JdbcTemplate jdbc;

    @MockBean
    private ImplementacionesClient implementaciones;

    @BeforeEach
    void preparar() {
        jdbc.update("DELETE FROM configuracion_cobro");
        when(implementaciones.proyecto("P-1"))
                .thenReturn(Optional.of(new ProyectoImplementaciones("P-1", "Alta", "Por hora")));
    }

    @Test
    void guardaYRecuperaLaConfiguracion() {
        service.guardar("P-1", Modalidad.LLAVE_EN_MANO, null, new BigDecimal("1000"));

        assertThat(service.obtener("P-1").precioAcordado()).isEqualByComparingTo("1000");
    }

    @Test
    void volverAGuardarReemplaza() {
        service.guardar("P-1", Modalidad.LLAVE_EN_MANO, null, new BigDecimal("1000"));
        service.guardar("P-1", Modalidad.TIEMPO_Y_MATERIALES, BigDecimal.TEN, null);

        assertThat(service.obtener("P-1").modalidad()).isEqualTo(Modalidad.TIEMPO_Y_MATERIALES);
        assertThat(service.obtener("P-1").precioAcordado()).isNull();
    }

    @Test
    void rechazaUnProyectoInexistente() {
        assertThatThrownBy(() -> service.guardar("P-9", Modalidad.INTERNO, null, null))
                .isInstanceOf(EntidadNoEncontradaException.class);
    }

    @Test
    void avisaSiElProyectoNoEstaConfigurado() {
        assertThatThrownBy(() -> service.obtener("P-1"))
                .isInstanceOf(EntidadNoEncontradaException.class);
    }
}
