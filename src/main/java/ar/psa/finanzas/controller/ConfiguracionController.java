package ar.psa.finanzas.controller;

import ar.psa.finanzas.domain.ConfiguracionCobro;
import ar.psa.finanzas.domain.Modalidad;
import ar.psa.finanzas.service.ConfiguracionService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proyectos/{codigo}/configuracion")
public class ConfiguracionController {

    public record ConfiguracionRequest(Modalidad modalidad, BigDecimal markup, BigDecimal precioAcordado) {
    }

    private final ConfiguracionService service;

    public ConfiguracionController(ConfiguracionService service) {
        this.service = service;
    }

    @GetMapping
    public ConfiguracionCobro obtener(@PathVariable String codigo) {
        return service.obtener(codigo);
    }

    @PutMapping
    public ConfiguracionCobro guardar(@PathVariable String codigo, @RequestBody ConfiguracionRequest pedido) {
        return service.guardar(codigo, pedido.modalidad(), pedido.markup(), pedido.precioAcordado());
    }
}
