package ar.psa.finanzas.service;

import ar.psa.finanzas.domain.Perfil;
import java.math.BigDecimal;

public record EmpleadoConPerfil(String legajo, String nombre, BigDecimal costoHora, Perfil perfil) {
}
