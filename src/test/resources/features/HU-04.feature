# language: es
@HU-04
Característica: Costo y facturable de un proyecto
  Como Gerente de Administración y Finanzas
  Quiero ver horas, costo y facturable de un proyecto
  Para saber cuánto cuesta y cuánto cobrar

  Antecedentes:
    Dado que Implementaciones tiene el proyecto "P-1"
    Y que Implementaciones tiene al empleado "L-1" llamado "Ana"
    Y que el proyecto "P-1" tiene una tarea de 10 horas a cargo de "L-1"

  Escenario: Tiempo y materiales
    Dado que existe el perfil "Senior" con tarifa 40
    Cuando asigno el perfil "Senior" al legajo "L-1"
    Y configuro el proyecto "P-1" como "TIEMPO_Y_MATERIALES"
    Y consulto el resumen de "P-1"
    Entonces la respuesta tiene estado 200
    Y el resumen indica costo 250 y facturable 520

  Escenario: Proyecto sin configurar
    Cuando consulto el resumen de "P-1"
    Entonces la respuesta tiene estado 409
    Y el código de error es "PROYECTO_SIN_CONFIGURAR"
