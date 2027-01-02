package ar.psa.finanzas.controller;

import ar.psa.finanzas.service.ResumenProyecto;
import ar.psa.finanzas.service.ResumenService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResumenController {

    private final ResumenService service;

    public ResumenController(ResumenService service) {
        this.service = service;
    }

    @GetMapping("/api/proyectos/{codigo}/resumen")
    public ResumenProyecto resumen(@PathVariable String codigo) {
        return service.resumir(codigo);
    }
}
