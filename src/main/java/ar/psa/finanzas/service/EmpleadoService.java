package ar.psa.finanzas.service;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.domain.Perfil;
import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import ar.psa.finanzas.domain.exception.ValidacionException;
import ar.psa.finanzas.repository.EmpleadoPerfilRepository;
import ar.psa.finanzas.repository.PerfilRepository;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpleadoService {

    private final ImplementacionesClient implementaciones;
    private final PerfilRepository perfiles;
    private final EmpleadoPerfilRepository asignaciones;

    public EmpleadoService(ImplementacionesClient implementaciones, PerfilRepository perfiles,
            EmpleadoPerfilRepository asignaciones) {
        this.implementaciones = implementaciones;
        this.perfiles = perfiles;
        this.asignaciones = asignaciones;
    }

    @Transactional
    public void asignarPerfil(String legajo, Long perfilId) {
        if (perfilId == null) {
            throw new ValidacionException("El perfil es obligatorio");
        }
        perfiles.buscarPorId(perfilId)
                .orElseThrow(() -> new EntidadNoEncontradaException("No existe el perfil " + perfilId));
        if (implementaciones.empleados().stream().noneMatch(e -> e.legajo().equals(legajo))) {
            throw new EntidadNoEncontradaException("No existe el empleado " + legajo);
        }
        asignaciones.asignar(legajo, perfilId);
    }

    public List<EmpleadoConPerfil> listar() {
        Map<Long, Perfil> porId = perfiles.listar().stream()
                .collect(Collectors.toMap(Perfil::id, Function.identity()));
        Map<String, Long> porLegajo = asignaciones.asignaciones();
        return implementaciones.empleados().stream()
                .map(e -> new EmpleadoConPerfil(e.legajo(), e.nombre(), e.costoHora(),
                        porId.get(porLegajo.get(e.legajo()))))
                .toList();
    }
}
