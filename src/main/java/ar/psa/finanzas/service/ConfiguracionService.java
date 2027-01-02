package ar.psa.finanzas.service;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.domain.ConfiguracionCobro;
import ar.psa.finanzas.domain.Modalidad;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import ar.psa.finanzas.repository.ConfiguracionRepository;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConfiguracionService {

    private final ImplementacionesClient implementaciones;
    private final ConfiguracionRepository configuraciones;

    public ConfiguracionService(ImplementacionesClient implementaciones,
            ConfiguracionRepository configuraciones) {
        this.implementaciones = implementaciones;
        this.configuraciones = configuraciones;
    }

    @Transactional
    public ConfiguracionCobro guardar(String proyectoCodigo, Modalidad modalidad,
            BigDecimal markup, BigDecimal precioAcordado) {
        ConfiguracionCobro configuracion =
                new ConfiguracionCobro(proyectoCodigo, modalidad, markup, precioAcordado);
        if (implementaciones.proyecto(proyectoCodigo).isEmpty()) {
            throw new EntidadNoEncontradaException("No existe el proyecto " + proyectoCodigo);
        }
        configuraciones.guardar(configuracion);
        return configuracion;
    }

    public ConfiguracionCobro obtener(String proyectoCodigo) {
        return configuraciones.buscar(proyectoCodigo)
                .orElseThrow(() -> new EntidadNoEncontradaException(
                        "El proyecto " + proyectoCodigo + " no está configurado"));
    }
}
