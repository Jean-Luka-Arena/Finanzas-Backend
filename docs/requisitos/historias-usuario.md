# Historias de usuario
Actor: Gerente de Administración y Finanzas.

## HU-01 — Definir tarifas por perfil
Quiero definir la tarifa por hora de cada perfil para valorizar las horas.
- Se crea "Senior" con tarifa 40; queda disponible.
- Se rechaza un nombre repetido o una tarifa menor o igual a 0.

## HU-02 — Asignar perfiles
Quiero asignar un perfil a cada empleado para aplicarle su tarifa.
- Un legajo existente queda con un único perfil; reasignar lo reemplaza.
- Se rechaza un legajo que no existe en Implementaciones.

## HU-03 — Configurar el cobro de un proyecto
Quiero definir modalidad, markup y precio para calcular cada proyecto como se contrató.
- T&M sin markup informado usa 30 %.
- Llave en mano exige precio acordado mayor a 0.
- No se puede cambiar la modalidad si hay paquetes vigentes.

## HU-04 — Consultar costo y facturable
Quiero ver horas, costo y facturable de un proyecto para saber cuánto cuesta y cuánto cobrar.
- Con 10 h de un empleado con costo 25 y perfil de tarifa 40, markup 30 %: costo 250,00 y facturable 520,00.
- Un empleado sin perfil aparece como aviso.

## HU-05 — Armar un paquete de cobro
Quiero agrupar lo pendiente para saber qué se está cobrando ahora.
- El primer paquete toma todas las horas; el siguiente, solo las nuevas.
- Sin horas pendientes, se rechaza.
- En llave en mano se indica monto y entregable, sin superar el precio.

## HU-06 — Seguir los cobros
Quiero marcar paquetes como cobrados para saber hasta dónde está cobrado.
- Se ve cobrado, pendiente de cobro y sin empaquetar.
- Anular un paquete pendiente libera sus horas.
- Un paquete cobrado no se anula.
