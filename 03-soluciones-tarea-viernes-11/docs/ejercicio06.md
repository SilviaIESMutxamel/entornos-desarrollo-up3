# Ejercicio 6. Centro deportivo

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio06.md)

Para resolver este ejercicio por partes, empezaría por los trabajadores. Una vez dibujada la herencia, añadiría el centro, la ficha laboral y las instalaciones. Dejaría para el final las actividades y las inscripciones.

![Ejercicio 6. Centro deportivo](../img/ejercicio06.png)

[Código PlantUML](../diagramas/ejercicio06.puml)

### ¿Qué tienen en común los tres tipos de trabajadores?

Todos tienen DNI, nombre, teléfono y salario. He colocado estos atributos en `Trabajador`. En cada subclase añado el dato que la diferencia de las demás, ya sea la especialidad deportiva, el turno o el área de especialización.

El enunciado nos da dos pistas. No se pueden crear trabajadores genéricos, así que `Trabajador` es abstracta. Además, cada tipo de trabajador calcula su salario mensual de forma distinta. Por eso también he declarado abstracto el método `calcularSalarioMensual()`.

### ¿Qué ocurre si un trabajador cambia de centro?

Cambia su relación con el centro y conserva su ficha laboral. Cada trabajador pertenece a un centro y cada centro puede tener varios trabajadores o ninguno. Entre ambos he utilizado una asociación.

En cambio, si eliminamos al trabajador, se elimina su ficha. Hay una ficha por trabajador y un trabajador por ficha. Es una composición con multiplicidad `1` en ambos extremos y el rombo negro junto a `Trabajador`.

Las instalaciones pueden seguir existiendo aunque eliminemos el centro. He utilizado una agregación. Junto a `CentroDeportivo` aparece `0..1` porque una instalación puede quedarse sin centro asignado. Un centro puede disponer de cero o más instalaciones.

### ¿Quién dirige las actividades y quién se apunta?

Cada actividad tiene un único monitor y se desarrolla en una única instalación. Tanto el monitor como la instalación pueden tener varias actividades o ninguna. Los socios pueden apuntarse a varias actividades y una actividad puede tener varios socios inscritos. En esta última relación, el mínimo es cero en los dos extremos.

### ¿Para qué necesitamos la interfaz?

Un socio y un trabajador pueden generar su tarjeta, pero un socio no es un tipo de trabajador. La interfaz `Identificable` permite exigirles a ambos la operación `generarTarjeta(): String`. Al implementarla en `Trabajador`, los tres tipos de trabajadores ya la heredan.

[Volver al índice](../README.md)
