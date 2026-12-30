package ar.psa.finanzas.domain;

import java.math.BigDecimal;

/** Pendiente: validaciones de HU-01. */
public record Perfil(Long id, String nombre, BigDecimal tarifaHora) {
}
