package ar.psa.finanzas.domain;

import ar.psa.finanzas.domain.exception.ValidacionException;
import java.math.BigDecimal;

public record ConfiguracionCobro(String proyectoCodigo, Modalidad modalidad,
        BigDecimal markup, BigDecimal precioAcordado) {

    private static final BigDecimal MARKUP_POR_DEFECTO = new BigDecimal("30");

    public ConfiguracionCobro {
        if (modalidad == null) {
            throw new ValidacionException("La modalidad es obligatoria");
        }
        if (modalidad == Modalidad.INTERNO) {
            markup = BigDecimal.ZERO;
        } else if (markup == null) {
            markup = MARKUP_POR_DEFECTO;
        }
        if (markup.signum() < 0) {
            throw new ValidacionException("El markup no puede ser negativo");
        }
        if (modalidad != Modalidad.LLAVE_EN_MANO) {
            precioAcordado = null;
        } else if (precioAcordado == null || precioAcordado.signum() <= 0) {
            throw new ValidacionException("Llave en mano requiere un precio acordado mayor a 0");
        }
    }
}
