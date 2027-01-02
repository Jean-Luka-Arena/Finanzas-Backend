# language: es
@HU-03
Característica: Configuración de cobro de un proyecto
  Como Gerente de Administración y Finanzas
  Quiero definir modalidad, markup y precio
  Para calcular cada proyecto como se contrató

  Antecedentes:
    Dado que Implementaciones tiene el proyecto "P-1"

  Escenario: Tiempo y materiales con markup por defecto
    Cuando configuro el proyecto "P-1" como "TIEMPO_Y_MATERIALES"
    Entonces la respuesta tiene estado 200
    Y el proyecto "P-1" figura con markup 30

  Escenario: Llave en mano sin precio
    Cuando configuro el proyecto "P-1" como "LLAVE_EN_MANO"
    Entonces la respuesta tiene estado 400
    Y el código de error es "DATOS_INVALIDOS"

  Escenario: Proyecto inexistente
    Cuando configuro el proyecto "P-9" como "INTERNO"
    Entonces la respuesta tiene estado 404
    Y el código de error es "NO_ENCONTRADO"
