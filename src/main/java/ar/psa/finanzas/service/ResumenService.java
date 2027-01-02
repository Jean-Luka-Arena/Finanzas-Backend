package ar.psa.finanzas.service;

import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.client.TareaImplementaciones;
import ar.psa.finanzas.domain.ConfiguracionCobro;
import ar.psa.finanzas.domain.Modalidad;
import ar.psa.finanzas.domain.exception.ProyectoSinConfigurarException;
import ar.psa.finanzas.repository.ConfiguracionRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ResumenService {

    private static final BigDecimal CIEN = new BigDecimal("100");

    private final ImplementacionesClient implementaciones;
    private final ConfiguracionRepository configuraciones;
    private final EmpleadoService empleados;

    public ResumenService(ImplementacionesClient implementaciones,
            ConfiguracionRepository configuraciones, EmpleadoService empleados) {
        this.implementaciones = implementaciones;
        this.configuraciones = configuraciones;
        this.empleados = empleados;
    }

    public ResumenProyecto resumir(String proyectoCodigo) {
        ConfiguracionCobro configuracion = configuraciones.buscar(proyectoCodigo)
                .orElseThrow(() -> new ProyectoSinConfigurarException(
                        "El proyecto " + proyectoCodigo + " no está configurado"));
        Map<String, EmpleadoConPerfil> porLegajo = empleados.listar().stream()
                .collect(Collectors.toMap(EmpleadoConPerfil::legajo, Function.identity()));
        Map<String, ResumenProyecto.Detalle> detalle = new LinkedHashMap<>();
        Set<String> avisos = new LinkedHashSet<>();

        for (TareaImplementaciones tarea : implementaciones.tareas(proyectoCodigo)) {
            BigDecimal horas = tarea.tiempoReal();
            if (horas == null || horas.signum() <= 0) {
                continue;
            }
            String legajo = tarea.empleadoLegajo();
            EmpleadoConPerfil empleado = legajo == null ? null : porLegajo.get(legajo);
            ResumenProyecto.Detalle linea = new ResumenProyecto.Detalle(
                    legajo,
                    empleado == null ? null : empleado.nombre(),
                    empleado == null || empleado.perfil() == null ? null : empleado.perfil().nombre(),
                    horas,
                    costo(tarea, empleado, avisos),
                    facturable(configuracion, horas, legajo, empleado, avisos));
            detalle.merge(String.valueOf(legajo), linea, ResumenService::sumar);
        }

        List<ResumenProyecto.Detalle> lineas = new ArrayList<>(detalle.values());
        BigDecimal facturableTotal = configuracion.modalidad() == Modalidad.LLAVE_EN_MANO
                ? configuracion.precioAcordado()
                : total(lineas, ResumenProyecto.Detalle::facturable);
        return new ResumenProyecto(proyectoCodigo, configuracion.modalidad(),
                total(lineas, ResumenProyecto.Detalle::horas),
                total(lineas, ResumenProyecto.Detalle::costo),
                facturableTotal, lineas, new ArrayList<>(avisos));
    }

    private static BigDecimal costo(TareaImplementaciones tarea, EmpleadoConPerfil empleado,
            Set<String> avisos) {
        BigDecimal costoHora = tarea.costoHoraAplicado();
        if (costoHora == null && empleado != null) {
            costoHora = empleado.costoHora();
        }
        if (costoHora == null) {
            avisos.add("La tarea " + tarea.codigo() + " no tiene costo por hora");
            return BigDecimal.ZERO;
        }
        return redondear(tarea.tiempoReal().multiply(costoHora));
    }

    private static BigDecimal facturable(ConfiguracionCobro configuracion, BigDecimal horas,
            String legajo, EmpleadoConPerfil empleado, Set<String> avisos) {
        if (configuracion.modalidad() != Modalidad.TIEMPO_Y_MATERIALES) {
            return BigDecimal.ZERO;
        }
        if (empleado == null || empleado.perfil() == null) {
            avisos.add("El empleado " + legajo + " no tiene perfil asignado");
            return BigDecimal.ZERO;
        }
        BigDecimal factor = BigDecimal.ONE.add(configuracion.markup().divide(CIEN));
        return redondear(horas.multiply(empleado.perfil().tarifaHora()).multiply(factor));
    }

    private static BigDecimal redondear(BigDecimal monto) {
        return monto.setScale(2, RoundingMode.HALF_UP);
    }

    private static ResumenProyecto.Detalle sumar(ResumenProyecto.Detalle a, ResumenProyecto.Detalle b) {
        return new ResumenProyecto.Detalle(a.legajo(), a.nombre(), a.perfil(),
                a.horas().add(b.horas()), a.costo().add(b.costo()), a.facturable().add(b.facturable()));
    }

    private static BigDecimal total(List<ResumenProyecto.Detalle> lineas,
            Function<ResumenProyecto.Detalle, BigDecimal> campo) {
        return lineas.stream().map(campo).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
