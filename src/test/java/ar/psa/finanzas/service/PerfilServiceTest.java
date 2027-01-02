package ar.psa.finanzas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ar.psa.finanzas.domain.Perfil;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import ar.psa.finanzas.domain.exception.PerfilDuplicadoException;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
@AutoConfigureTestDatabase
class PerfilServiceTest {

    @Autowired
    private PerfilService service;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void vaciar() {
        jdbc.update("DELETE FROM empleado_perfil");
        jdbc.update("DELETE FROM perfil");
    }

    @Test
    void creaYListaUnPerfil() {
        Perfil creado = service.crear("Senior", new BigDecimal("40"));

        assertThat(creado.id()).isNotNull();
        assertThat(service.listar()).extracting(Perfil::nombre).containsExactly("Senior");
    }

    @Test
    void rechazaNombreRepetidoSinImportarMayusculas() {
        service.crear("Senior", BigDecimal.TEN);

        assertThatThrownBy(() -> service.crear("senior", BigDecimal.TEN))
                .isInstanceOf(PerfilDuplicadoException.class);
    }

    @Test
    void modificaLaTarifaConservandoElNombre() {
        Perfil creado = service.crear("Junior", new BigDecimal("20"));

        Perfil modificado = service.modificar(creado.id(), "Junior", new BigDecimal("22.50"));

        assertThat(modificado.tarifaHora()).isEqualByComparingTo("22.50");
        assertThat(service.listar()).singleElement()
                .satisfies(p -> assertThat(p.tarifaHora()).isEqualByComparingTo("22.50"));
    }

    @Test
    void rechazaRenombrarAlNombreDeOtroPerfil() {
        service.crear("Senior", BigDecimal.TEN);
        Perfil junior = service.crear("Junior", BigDecimal.ONE);

        assertThatThrownBy(() -> service.modificar(junior.id(), "Senior", BigDecimal.ONE))
                .isInstanceOf(PerfilDuplicadoException.class);
    }

    @Test
    void rechazaModificarUnPerfilInexistente() {
        assertThatThrownBy(() -> service.modificar(999L, "Senior", BigDecimal.TEN))
                .isInstanceOf(EntidadNoEncontradaException.class);
    }
}
