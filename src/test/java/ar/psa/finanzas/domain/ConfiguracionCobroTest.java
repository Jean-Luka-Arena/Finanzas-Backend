package ar.psa.finanzas.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ar.psa.finanzas.domain.exception.ValidacionException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class ConfiguracionCobroTest {

    private static ConfiguracionCobro configurar(Modalidad modalidad, String markup, String precio) {
        return new ConfiguracionCobro("P-1", modalidad,
                markup == null ? null : new BigDecimal(markup),
                precio == null ? null : new BigDecimal(precio));
    }

    @Test
    void usaMarkupDel30SiNoSeInforma() {
        assertThat(configurar(Modalidad.TIEMPO_Y_MATERIALES, null, null).markup())
                .isEqualByComparingTo("30");
    }

    @Test
    void tiempoYMaterialesDescartaElPrecio() {
        assertThat(configurar(Modalidad.TIEMPO_Y_MATERIALES, "10", "500").precioAcordado()).isNull();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = "0")
    void llaveEnManoExigePrecioPositivo(String precio) {
        assertThatThrownBy(() -> configurar(Modalidad.LLAVE_EN_MANO, null, precio))
                .isInstanceOf(ValidacionException.class);
    }

    @Test
    void internoNoTieneMarkupNiPrecio() {
        ConfiguracionCobro interno = configurar(Modalidad.INTERNO, "20", "500");

        assertThat(interno.markup()).isEqualByComparingTo("0");
        assertThat(interno.precioAcordado()).isNull();
    }

    @Test
    void rechazaMarkupNegativo() {
        assertThatThrownBy(() -> configurar(Modalidad.TIEMPO_Y_MATERIALES, "-1", null))
                .isInstanceOf(ValidacionException.class);
    }

    @Test
    void exigeModalidad() {
        assertThatThrownBy(() -> configurar(null, null, null))
                .isInstanceOf(ValidacionException.class);
    }
}
