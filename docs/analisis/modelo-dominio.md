# Modelo de dominio conceptual
`Proyecto`, `Tarea` y `Empleado` son de Implementaciones: Finanzas los referencia por código y no los copia.

```mermaid
classDiagram
  Perfil "1" -- "0..*" Empleado : clasifica
  Proyecto "1" -- "0..1" ConfiguracionCobro
  Proyecto "1" -- "0..*" PaqueteCobro
  PaqueteCobro "1" *-- "0..*" LineaCobro
  Tarea "1" -- "0..*" LineaCobro
  Empleado "1" -- "0..*" Tarea : responsable
  class Perfil { nombre; tarifaHora }
  class ConfiguracionCobro { modalidad; markup; precioAcordado }
  class PaqueteCobro { estado; monto; entregable; fechaEntrega; fechaCobro; referenciaCrm }
  class LineaCobro { horas; tarifaHora; markup; monto }
```

- `LineaCobro` es la foto de las horas tomadas de una tarea. En llave en mano el paquete no tiene líneas.
- `referenciaCrm` es un texto opcional para anotar la factura emitida en Spring CRM. Un paquete **no** es una factura.
