# Ejercicio 5. Reservas de salas

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio05.md)

Imaginad que reserváis el salón de actos durante dos horas y un aula durante una hora. En este modelo podéis hacer una única reserva con dos líneas. Así podemos indicar las horas y el precio por hora de cada sala por separado.

![Ejercicio 5. Reservas de salas](../img/ejercicio05.png)

[Código PlantUML](../diagramas/ejercicio05.puml)

`Cliente` y `Empleado` heredan de `Persona` el nombre, el DNI y el método `consultarDatos()`. La clase `Persona` es abstracta. Del cliente guardamos también el teléfono y del empleado, el turno.

El cliente solicita la reserva mediante `solicitarReserva()`. Puede tener varias o ninguna, pero cada reserva corresponde a un único cliente. El empleado utiliza `confirmarReserva()` para confirmarla. Fijaos en la línea discontinua. Representa una dependencia y no nos dice cuántas reservas tiene asignadas el empleado.

De la reserva guardamos el código y la fecha. El método `calcularImporte()` permite obtener el total. Cada línea pertenece a una única reserva y hace referencia a una sala, de la que conocemos el nombre y la capacidad.

Si eliminamos la reserva del ejemplo, se eliminan sus dos líneas. El salón de actos y el aula siguen disponibles para otras reservas. También se mantienen el cliente y el empleado.

### ¿Se pueden dar estas situaciones?

| Situación | Respuesta |
|---|---|
| a) Un cliente sin reservas | Sí. Puede estar registrado y no haber solicitado ninguna (`0..*`). |
| b) Una reserva sin líneas | No. El mínimo que figura junto a `LineaReserva` es uno (`1..*`). |
| c) Una sala en varias líneas | Sí. La misma sala puede aparecer en distintas líneas (`0..*`). |
| d) Una línea en dos reservas | No. Cada línea pertenece a una única reserva (`1`). |

[Ver el diagrama original del enunciado](../img/enunciado05.png)

[Volver al índice](../README.md)
