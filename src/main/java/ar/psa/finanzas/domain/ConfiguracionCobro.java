package ar.psa.finanzas.domain;

import java.math.BigDecimal;

/** Pendiente: reglas de HU-03. */
public record ConfiguracionCobro(String proyectoCodigo, Modalidad modalidad,
        BigDecimal markup, BigDecimal precioAcordado) {
}
