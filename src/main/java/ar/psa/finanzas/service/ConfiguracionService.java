package ar.psa.finanzas.service;

import ar.psa.finanzas.domain.ConfiguracionCobro;
import ar.psa.finanzas.domain.Modalidad;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

/** Pendiente: implementación de HU-03. */
@Service
public class ConfiguracionService {

    public ConfiguracionCobro guardar(String proyectoCodigo, Modalidad modalidad,
            BigDecimal markup, BigDecimal precioAcordado) {
        throw new UnsupportedOperationException("HU-03 pendiente");
    }

    public ConfiguracionCobro obtener(String proyectoCodigo) {
        throw new UnsupportedOperationException("HU-03 pendiente");
    }
}
