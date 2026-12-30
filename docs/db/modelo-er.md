# Modelo ER

| Tabla | Columnas | Restricciones |
| --- | --- | --- |
| `perfil` | `id`, `nombre`, `tarifa_hora` | `nombre` único; tarifa > 0 |
| `empleado_perfil` | `legajo` (PK), `perfil_id` (FK) | un perfil por legajo |
| `configuracion_cobro` | `proyecto_codigo` (PK), `modalidad`, `markup`, `precio_acordado` | markup ≥ 0; precio obligatorio en llave en mano |
| `paquete_cobro` | `id`, `proyecto_codigo` (FK), `estado`, `monto`, `entregable`, `fecha_creacion`, `fecha_entrega`, `fecha_cobro`, `referencia_crm` | estado en `PENDIENTE`, `COBRADO`, `ANULADO` |
| `linea_cobro` | `id`, `paquete_id` (FK), `tarea_codigo`, `legajo`, `horas`, `tarifa_hora`, `markup`, `monto` | horas > 0 |

Montos y horas en `NUMERIC(14,2)`. Las líneas de paquetes anulados se conservan y no cuentan.
La creación de un paquete es transaccional y bloquea la fila de `configuracion_cobro` del proyecto, para no empaquetar dos veces las mismas horas.
