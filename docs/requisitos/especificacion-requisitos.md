# Especificación de requisitos

## Actor
Gerente de Administración y Finanzas.

## Requisitos funcionales
| ID | Descripción |
| --- | --- |
| RF-01 | Dar de alta y modificar perfiles con su tarifa por hora. |
| RF-02 | Asignar un perfil a un empleado de Implementaciones. |
| RF-03 | Configurar por proyecto la modalidad (`TIEMPO_Y_MATERIALES`, `LLAVE_EN_MANO`, `INTERNO`), el markup y, en llave en mano, el precio acordado. |
| RF-04 | Consultar costo, monto facturable y horas de un proyecto, con detalle por empleado y perfil. |
| RF-05 | Crear un paquete de cobro con lo pendiente de un proyecto. |
| RF-06 | Registrar el entregable, marcar un paquete como cobrado o anularlo. |
| RF-07 | Consultar por proyecto lo cobrado, lo que está en paquetes pendientes y lo que falta empaquetar. |

## Reglas de negocio
| ID | Regla |
| --- | --- |
| RN-01 | Costo = horas reales × `costoHoraAplicado` de la tarea; si Implementaciones no lo informa, `costoHora` actual del empleado. |
| RN-02 | Facturable (T&M) = horas × tarifa del perfil × (1 + markup/100), redondeado a 2 decimales (HALF_UP) por línea. |
| RN-03 | El markup por defecto es 30 % (dato ficticio) y se puede cambiar por proyecto; no puede ser negativo. |
| RN-04 | Llave en mano: el facturable es el precio acordado; los paquetes se definen por monto y entregable, y su suma no lo supera. |
| RN-05 | Interno: tiene costo y facturable 0; no admite paquetes. |
| RN-06 | Un paquete congela horas, tarifa, markup y montos. Cambiar tarifas no altera paquetes existentes. |
| RN-07 | Una hora no puede estar en dos paquetes vigentes. Anular un paquete la libera. |
| RN-08 | Estados: `PENDIENTE` → `COBRADO` o `ANULADO`. Ambos son finales. |
| RN-09 | En llave en mano no se cobra sin fecha de entrega del entregable. |
| RN-10 | Si un empleado con horas no tiene perfil, la consulta lo avisa y no se puede crear el paquete. |
| RN-11 | Las tareas canceladas con horas reales cuentan: el trabajo se hizo. |
| RN-12 | Si las horas de una tarea bajan por debajo de lo ya empaquetado, lo pendiente es 0 y se avisa la diferencia. |

## Requisitos no funcionales
- Montos con `BigDecimal`, nunca punto flotante.
- Si Implementaciones no responde, devolver `503` en los cálculos; los paquetes guardados se siguen pudiendo consultar. Tolerar el arranque lento de Render (timeout de 60 s).
- Sin login en esta etapa; solo datos ficticios.

## Supuestos a confirmar
- **S-01:** la tarifa del perfil es el precio base por hora sobre el que se aplica el markup, y el costo real sale de `costoHora`. La alternativa es usar `costoHora` como base del markup.
- **S-02:** `INTERNO` entra en esta etapa solo para no facturar proyectos propios.
