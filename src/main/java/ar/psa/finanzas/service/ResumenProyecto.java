package ar.psa.finanzas.service;

import ar.psa.finanzas.domain.Modalidad;
import java.math.BigDecimal;
import java.util.List;

public record ResumenProyecto(String proyectoCodigo, Modalidad modalidad, BigDecimal horas,
        BigDecimal costo, BigDecimal facturable, List<Detalle> detalle, List<String> avisos) {

    public record Detalle(String legajo, String nombre, String perfil, BigDecimal horas,
            BigDecimal costo, BigDecimal facturable) {
    }
}
