# Ejercicio 10. Organización cultural

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio10.md)

¿Puede un usuario haber pedido prestados ocho libros si el máximo son cinco? Sí. Imaginad que en septiembre se llevó cinco, los devolvió en octubre y en noviembre pidió otros tres. Ha realizado ocho préstamos y ahora mismo tiene tres activos.

![Ejercicio 10. Organización cultural](../img/ejercicio10.png)

[Código PlantUML](../diagramas/ejercicio10.puml)

Por eso he puesto `0..*` junto a `Prestamo`. Si pusiéramos `0..5`, al llegar al sexto préstamo tendríamos un problema, aunque el usuario hubiese devuelto todos los anteriores.

El límite de **cinco préstamos activos simultáneamente por usuario** queda recogido en la nota del diagrama. He supuesto que `fechaFin` es la fecha real de devolución y queda sin informar hasta que se devuelve el ejemplar. Con ese criterio, antes de tramitar otro préstamo contaríamos los que siguen sin fecha de fin.

Cada préstamo corresponde a un único usuario y a un único ejemplar. Un mismo ejemplar puede prestarse muchas veces a lo largo del tiempo. Las fechas se guardan en `Prestamo` porque cambian cada vez que alguien se lleva ese libro o ese disco.

Por último, he agrupado el identificador, el título y el autor en la clase abstracta `ObjetoPrestamo`. En `Libro` solo hace falta añadir el número de páginas y en `Disco`, la discográfica.

[Volver al índice](../README.md)
