package ar.psa.finanzas.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ar.psa.finanzas.domain.exception.ValidacionException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PerfilTest {

    @Test
    void recortaLosEspaciosDelNombre() {
        assertThat(new Perfil(null, "  Senior ", BigDecimal.TEN).nombre()).isEqualTo("Senior");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void rechazaNombreVacio(String nombre) {
        assertThatThrownBy(() -> new Perfil(null, nombre, BigDecimal.TEN))
                .isInstanceOf(ValidacionException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void rechazaTarifaNoPositiva(String tarifa) {
        assertThatThrownBy(() -> new Perfil(null, "Senior", new BigDecimal(tarifa)))
                .isInstanceOf(ValidacionException.class);
    }

    @Test
    void rechazaTarifaAusente() {
        assertThatThrownBy(() -> new Perfil(null, "Senior", null))
                .isInstanceOf(ValidacionException.class);
    }
}
