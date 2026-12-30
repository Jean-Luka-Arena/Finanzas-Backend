package ar.psa.finanzas.service;

import ar.psa.finanzas.domain.Perfil;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

/** Pendiente: implementación de HU-01. */
@Service
public class PerfilService {

    public Perfil crear(String nombre, BigDecimal tarifaHora) {
        throw new UnsupportedOperationException("HU-01 pendiente");
    }

    public Perfil modificar(Long id, String nombre, BigDecimal tarifaHora) {
        throw new UnsupportedOperationException("HU-01 pendiente");
    }

    public List<Perfil> listar() {
        throw new UnsupportedOperationException("HU-01 pendiente");
    }
}
