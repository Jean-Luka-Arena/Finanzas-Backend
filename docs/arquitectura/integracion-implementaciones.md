# Datos de horas que expone Implementaciones

> Fuente: código del frontend (`app.js`, tests e2e) y su documentación. No se pudo consultar el OpenAPI desplegado ni se revisó el código de ese backend: **verificar los nombres contra `/v3/api-docs` antes de programar el cliente HTTP.**

## Endpoints a consumir (solo lectura)
| Endpoint | Campos que usa Finanzas |
| --- | --- |
| `GET /api/proyectos` | `codigo`, `nombre`, `clienteCodigo`, `estado`, `modalidadCobro`, `horasEstimadas`, `horasAcumuladas`, `costoAcumulado` |
| `GET /api/proyectos/{codigo}/tareas` | `codigo`, `empleadoLegajo`, `tiempoEstimado`, `tiempoReal`, `estado`, `fechaInicio` |
| `GET /api/empleados` | `legajo`, `nombre`, `costoHora` |

## Limitaciones y cómo se resuelven
| Lo que no hay | Consecuencia | Resolución |
| --- | --- | --- |
| Fecha de cada imputación: `tiempoReal` es un total por tarea que se sobrescribe | No se puede facturar "las horas de noviembre" | Cada paquete guarda las horas tomadas por tarea; lo pendiente es `tiempoReal - horas ya empaquetadas` |
| Perfil o seniority del empleado | No se puede aplicar tarifa por perfil | Finanzas asigna un perfil a cada legajo |
| `modalidadCobro` es texto libre | No sirve para decidir cómo calcular | Finanzas configura la modalidad de cada proyecto |
| Tipo de hora (normal, extra) | Todas valen igual | Fuera de la etapa 1 |
| Moneda de `costoHora` | Ambigüedad | Se asume una única moneda |

El modelo de dominio de la tribu define `ImputacionHoras` (con fecha y tipo), pero la API no la expone.

La pantalla deja de permitir cambiar el responsable de una tarea cuando ya tiene horas reales, así que atribuir las horas al responsable es confiable.
