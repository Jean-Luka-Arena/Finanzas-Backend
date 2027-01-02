package ar.psa.finanzas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.EmpleadoImplementaciones;
import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.domain.Perfil;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
@AutoConfigureTestDatabase
class EmpleadoServiceTest {

    @Autowired
    private EmpleadoService service;

    @Autowired
    private PerfilService perfiles;

    @Autowired
    private JdbcTemplate jdbc;

    @MockBean
    private ImplementacionesClient implementaciones;

    @BeforeEach
    void preparar() {
        jdbc.update("DELETE FROM empleado_perfil");
        jdbc.update("DELETE FROM perfil");
        when(implementaciones.empleados()).thenReturn(
                List.of(new EmpleadoImplementaciones("L-1", "Ana", new BigDecimal("25"))));
    }

    @Test
    void listaSinPerfilAlEmpleadoNoAsignado() {
        assertThat(service.listar()).singleElement()
                .satisfies(e -> assertThat(e.perfil()).isNull());
    }

    @Test
    void reasignarReemplazaElPerfil() {
        Perfil junior = perfiles.crear("Junior", BigDecimal.TEN);
        Perfil senior = perfiles.crear("Senior", new BigDecimal("40"));

        service.asignarPerfil("L-1", junior.id());
        service.asignarPerfil("L-1", senior.id());

        assertThat(service.listar()).singleElement()
                .satisfies(e -> assertThat(e.perfil().nombre()).isEqualTo("Senior"));
    }

    @Test
    void rechazaUnLegajoInexistente() {
        Perfil junior = perfiles.crear("Junior", BigDecimal.TEN);

        assertThatThrownBy(() -> service.asignarPerfil("L-9", junior.id()))
                .isInstanceOf(EntidadNoEncontradaException.class);
    }

    @Test
    void rechazaUnPerfilInexistente() {
        assertThatThrownBy(() -> service.asignarPerfil("L-1", 999L))
                .isInstanceOf(EntidadNoEncontradaException.class);
    }
}
