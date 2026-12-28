# Ejercicio 3. Herencia e interfaces

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio03.md)

Si habéis puesto el número de puertas en `Coche` y también en `CocheElectrico`, podéis quitarlo de esta última clase. Un coche eléctrico sigue siendo un coche y ya hereda esa característica.

![Ejercicio 3. Herencia e interfaces](../img/ejercicio03.png)

[Código PlantUML](../diagramas/ejercicio03.puml)

He definido `Vehiculo` como clase abstracta porque el enunciado indica que no podemos crear vehículos genéricos. Ahí he colocado la matrícula, la marca y la velocidad máxima, que son comunes a todos.

Con `calcularCoste()` ocurre algo parecido. Sabemos que tenemos que pasarle la distancia y que nos va a devolver un importe. Lo que todavía no sabemos en `Vehiculo` es cómo calcularlo. Por eso el método es abstracto y cada tipo de vehículo concreta su cálculo. He supuesto que el coche eléctrico tiene un cálculo propio. Si utilizara el mismo que cualquier otro coche, le bastaría con heredarlo.

¿Y dónde ponemos `recargar()`? Si lo incluimos en `Vehiculo`, también se lo estamos dando al camión y a la motocicleta. En este ejercicio solo se lo piden al coche eléctrico, que implementa la interfaz `Recargable`.

Fijaos en las dos líneas que salen de `CocheElectrico`. La continua apunta a `Coche` y representa la herencia. La discontinua apunta a `Recargable` y representa la realización de la interfaz. Las dos terminan en un triángulo hueco. En el diagrama veréis en cursiva el nombre de la clase abstracta y el de su método abstracto.

[Volver al índice](../README.md)
