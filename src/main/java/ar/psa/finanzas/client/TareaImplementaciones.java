package ar.psa.finanzas.client;

import java.math.BigDecimal;

/** costoHoraAplicado es opcional: la API actual todavía no lo expone. */
public record TareaImplementaciones(String codigo, String empleadoLegajo, String estado,
        BigDecimal tiempoReal, BigDecimal costoHoraAplicado) {
}
