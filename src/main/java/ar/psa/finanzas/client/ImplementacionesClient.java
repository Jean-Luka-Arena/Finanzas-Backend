package ar.psa.finanzas.client;

import java.util.List;
import java.util.Optional;

public interface ImplementacionesClient {

    List<EmpleadoImplementaciones> empleados();

    Optional<ProyectoImplementaciones> proyecto(String codigo);

    List<TareaImplementaciones> tareas(String codigoProyecto);
}
