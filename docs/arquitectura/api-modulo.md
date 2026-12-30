# API del módulo

| Método | Path | Descripción | HU |
| --- | --- | --- | --- |
| GET | `/api/health` | Salud | — |
| GET, POST | `/api/perfiles` | Listar y crear `{nombre, tarifaHora}` | 01 |
| PUT | `/api/perfiles/{id}` | Modificar | 01 |
| GET | `/api/empleados` | Empleados de Implementaciones con su perfil | 02 |
| PUT | `/api/empleados/{legajo}/perfil` | Asignar `{perfilId}` | 02 |
| GET, PUT | `/api/proyectos/{codigo}/configuracion` | `{modalidad, markup, precioAcordado}` | 03 |
| GET | `/api/proyectos/{codigo}/resumen` | Horas, costo, facturable, cobrado, pendiente, detalle y avisos | 04, 06 |
| GET, POST | `/api/proyectos/{codigo}/paquetes` | Listar y crear (llave en mano: `{monto, entregable}`) | 05 |
| PATCH | `/api/paquetes/{id}` | `{fechaEntrega}`, `{estado, referenciaCrm}` | 06 |

## Errores
`400` validación, `404` no existe, `409` regla de negocio (duplicado, sin pendientes, sin perfil, proyecto sin configurar, transición inválida), `503` Implementaciones no disponible.
