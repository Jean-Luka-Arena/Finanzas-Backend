# language: es
@HU-01
Característica: Tarifas por perfil
  Como Gerente de Administración y Finanzas
  Quiero definir la tarifa por hora de cada perfil
  Para valorizar las horas

  Escenario: Crear un perfil
    Cuando creo el perfil "Senior" con tarifa 40
    Entonces la respuesta tiene estado 201
    Y el perfil "Senior" figura con tarifa 40

  Escenario: Nombre repetido
    Dado que existe el perfil "Senior" con tarifa 40
    Cuando creo el perfil "Senior" con tarifa 50
    Entonces la respuesta tiene estado 409
    Y el perfil "Senior" figura con tarifa 40

  Esquema del escenario: Tarifa inválida
    Cuando creo el perfil "Senior" con tarifa <tarifa>
    Entonces la respuesta tiene estado 400

    Ejemplos:
      | tarifa |
      | 0      |
      | -5     |
