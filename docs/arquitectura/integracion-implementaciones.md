# Datos de horas que expone Implementaciones

> Fuente: `/v3/api-docs` del servicio desplegado (versión 0.0.2-SNAPSHOT).

## Endpoints a consumir (solo lectura)
| Endpoint | Campos que usa Finanzas |
| --- | --- |
| `GET /api/proyectos` | `codigo`, `nombre`, `clienteCodigo`, `estado`, `modalidadCobro`, `horasAcumuladas`, `costoAcumulado` |
| `GET /api/proyectos/{codigo}` | además `horasEstimadas` y `tareas` |
| `GET /api/proyectos/{codigo}/tareas` | `codigo`, `empleadoLegajo`, `tiempoEstimado`, `tiempoReal`, `estado`, `fechaInicio` |
| `GET /api/empleados` | `legajo`, `nombre`, `costoHora` |

## Limitaciones y cómo se resuelven
| Lo que no hay | Consecuencia | Resolución |
| --- | --- | --- |
| Fecha de cada imputación: `tiempoReal` es un total por tarea que se sobrescribe | No se puede facturar "las horas de noviembre" | Cada paquete guarda las horas tomadas por tarea; lo pendiente es `tiempoReal - horas ya empaquetadas` |
| Perfil o seniority del empleado | No se puede aplicar tarifa por perfil | Finanzas asigna un perfil a cada legajo |
| `modalidadCobro` es texto libre | No sirve para decidir cómo calcular | Finanzas configura la modalidad de cada proyecto |
| Tipo de hora (normal, extra) | Todas valen igual | Fuera de la etapa 1 |
| Alta de empleados: la API solo los lista | No se pueden cargar desde la API | Cargarlos en la base de Implementaciones |
| Moneda de `costoHora` | Ambigüedad | Se asume una única moneda |

El modelo de dominio de la tribu define `ImputacionHoras` (con fecha y tipo), pero la API no la expone.

La pantalla deja de permitir cambiar el responsable de una tarea cuando ya tiene horas reales, así que atribuir las horas al responsable es confiable.
