# Matriz de trazabilidad
| HU | Requisitos | Reglas | Evidencia | Feature previsto |
| --- | --- | --- | --- | --- |
| HU-01 | RF-01 | RN-06 | Minuta 2026-09-24-06 (costo por perfil) | `HU-01.feature` |
| HU-02 | RF-02 | RN-10 | Minuta 06; la API no expone perfil | `HU-02.feature` |
| HU-03 | RF-03 | RN-03, RN-04, RN-05 | Minutas 06 y 05 (modalidades) | `HU-03.feature` |
| HU-04 | RF-04 | RN-01, RN-02, RN-11 | Minuta 06 (markup, horas por cliente) | `HU-04.feature` |
| HU-05 | RF-05 | RN-04, RN-06, RN-07, RN-10, RN-12 | Minuta 06 (paquete de horas) | `HU-05.feature` |
| HU-06 | RF-06, RF-07 | RN-07, RN-08, RN-09 | Minuta 06 (marcar lo cobrado) | `HU-06.feature` |

Las minutas están en el repositorio del backend de Productos.

## Orden de implementación
HU-01 → HU-02 → HU-03 → HU-04 → HU-05 → HU-06. En cada una: primero feature y tests unitarios (en rojo), después el código.
