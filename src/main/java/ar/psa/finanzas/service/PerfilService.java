package ar.psa.finanzas.service;

import ar.psa.finanzas.domain.Perfil;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import ar.psa.finanzas.domain.exception.PerfilDuplicadoException;
import ar.psa.finanzas.repository.PerfilRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfilService {

    private final PerfilRepository perfiles;

    public PerfilService(PerfilRepository perfiles) {
        this.perfiles = perfiles;
    }

    public Perfil crear(String nombre, BigDecimal tarifaHora) {
        Perfil nuevo = new Perfil(null, nombre, tarifaHora);
        validarNombreLibre(nuevo);
        return perfiles.guardar(nuevo);
    }

    public Perfil modificar(Long id, String nombre, BigDecimal tarifaHora) {
        perfiles.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("No existe el perfil " + id));
        Perfil modificado = new Perfil(id, nombre, tarifaHora);
        validarNombreLibre(modificado);
        perfiles.actualizar(modificado);
        return modificado;
    }

    public List<Perfil> listar() {
        return perfiles.listar();
    }

    private void validarNombreLibre(Perfil perfil) {
        perfiles.buscarPorNombre(perfil.nombre())
                .filter(otro -> !otro.id().equals(perfil.id()))
                .ifPresent(otro -> {
                    throw new PerfilDuplicadoException("Ya existe el perfil " + otro.nombre());
                });
    }
}
