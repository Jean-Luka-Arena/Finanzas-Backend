package ar.psa.finanzas.domain;

import ar.psa.finanzas.domain.exception.ValidacionException;
import java.math.BigDecimal;

public record Perfil(Long id, String nombre, BigDecimal tarifaHora) {

    private static final int LARGO_MAXIMO_NOMBRE = 60;

    public Perfil {
        if (nombre == null || nombre.isBlank()) {
            throw new ValidacionException("El nombre del perfil es obligatorio");
        }
        nombre = nombre.strip();
        if (nombre.length() > LARGO_MAXIMO_NOMBRE) {
            throw new ValidacionException("El nombre no puede superar los 60 caracteres");
        }
        if (tarifaHora == null || tarifaHora.signum() <= 0) {
            throw new ValidacionException("La tarifa por hora debe ser mayor a 0");
        }
        if (tarifaHora.stripTrailingZeros().scale() > 2) {
            throw new ValidacionException("La tarifa admite hasta 2 decimales");
        }
    }
}
