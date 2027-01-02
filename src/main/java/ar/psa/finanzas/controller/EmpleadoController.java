package ar.psa.finanzas.controller;

import ar.psa.finanzas.service.EmpleadoConPerfil;
import ar.psa.finanzas.service.EmpleadoService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    public record AsignacionRequest(Long perfilId) {
    }

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<EmpleadoConPerfil> listar() {
        return service.listar();
    }

    @PutMapping("/{legajo}/perfil")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void asignar(@PathVariable String legajo, @RequestBody AsignacionRequest pedido) {
        service.asignarPerfil(legajo, pedido.perfilId());
    }
}
