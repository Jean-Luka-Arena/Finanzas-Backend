package ar.psa.finanzas.controller;

import ar.psa.finanzas.domain.Perfil;
import ar.psa.finanzas.service.PerfilService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/perfiles")
public class PerfilController {

    public record PerfilRequest(String nombre, BigDecimal tarifaHora) {
    }

    private final PerfilService service;

    public PerfilController(PerfilService service) {
        this.service = service;
    }

    @GetMapping
    public List<Perfil> listar() {
        return service.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Perfil crear(@RequestBody PerfilRequest pedido) {
        return service.crear(pedido.nombre(), pedido.tarifaHora());
    }

    @PutMapping("/{id}")
    public Perfil modificar(@PathVariable Long id, @RequestBody PerfilRequest pedido) {
        return service.modificar(id, pedido.nombre(), pedido.tarifaHora());
    }
}
