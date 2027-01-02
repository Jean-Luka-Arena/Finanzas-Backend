# language: es
@HU-02
Característica: Asignación de perfiles
  Como Gerente de Administración y Finanzas
  Quiero asignar un perfil a cada empleado
  Para aplicarle su tarifa

  Antecedentes:
    Dado que Implementaciones tiene al empleado "L-1" llamado "Ana"
    Y que existe el perfil "Senior" con tarifa 40

  Escenario: Asignar un perfil
    Cuando asigno el perfil "Senior" al legajo "L-1"
    Entonces la respuesta tiene estado 204
    Y el empleado "L-1" figura con el perfil "Senior"

  Escenario: Legajo inexistente
    Cuando asigno el perfil "Senior" al legajo "L-9"
    Entonces la respuesta tiene estado 404
    Y el código de error es "NO_ENCONTRADO"
