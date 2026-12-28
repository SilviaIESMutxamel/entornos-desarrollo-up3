# Ejercicio 2. Relaciones y multiplicidades

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio02.md)

Si dudáis de dónde colocar una multiplicidad, leed la relación en los dos sentidos. Vamos a hacerlo con el primer apartado.

### A. Biblioteca y libro

¿Cuántos libros puede tener una biblioteca? Desde ninguno hasta todos los que queramos. Escribimos `0..*` junto a `Libro`. ¿A cuántas bibliotecas puede pertenecer un libro a la vez? Como máximo a una. Escribimos `0..1` junto a `Biblioteca`.

![Ejercicio 2. Relaciones y multiplicidades a](../img/ejercicio02-a.png)

[Código PlantUML](../diagramas/ejercicio02-a.puml)

He optado por una **agregación** porque el libro puede cambiar de biblioteca y seguir existiendo aunque no pertenezca a ninguna.

### B. Examen y pregunta

![Ejercicio 2. Relaciones y multiplicidades b](../img/ejercicio02-b.png)

[Código PlantUML](../diagramas/ejercicio02-b.puml)

En este caso las preguntas se eliminan al borrar el examen. Es una **composición** y el rombo negro va junto a `Examen`. Cada pregunta pertenece a un único examen (`1`) y cada examen tiene, al menos, una pregunta (`1..*`).

### C. Médico y paciente

![Ejercicio 2. Relaciones y multiplicidades c](../img/ejercicio02-c.png)

[Código PlantUML](../diagramas/ejercicio02-c.puml)

Podemos dar de alta a un médico que todavía no haya atendido a nadie y registrar a un paciente que todavía no haya pasado por consulta. De ahí el cero en ambos extremos. Es una **asociación** de muchos a muchos (`0..*` en los dos lados).

### D. Ordenador y documento

![Ejercicio 2. Relaciones y multiplicidades d](../img/ejercicio02-d.png)

[Código PlantUML](../diagramas/ejercicio02-d.puml)

El ordenador recibe el documento como parámetro de un método y no se lo guarda. Es una **dependencia**. La flecha discontinua sale de `Ordenador` y apunta a `Documento`. Aquí no ponemos multiplicidades.

### E. Curso y alumno

![Ejercicio 2. Relaciones y multiplicidades e](../img/ejercicio02-e.png)

[Código PlantUML](../diagramas/ejercicio02-e.puml)

Es una **asociación**. Si habéis puesto `5..30` junto a `Curso`, leed lo que habéis dibujado. Estaríais diciendo que cada alumno tiene que matricularse en un mínimo de cinco cursos. El límite se refiere al número de alumnos, así que va junto a `Alumno`. Junto a `Curso` pondremos `0..*`.

### F. Factura y justificante

![Ejercicio 2. Relaciones y multiplicidades f](../img/ejercicio02-f.png)

[Código PlantUML](../diagramas/ejercicio02-f.puml)

Tenemos un justificante por factura y una factura por justificante (`1` en ambos extremos). Lo que nos lleva a elegir una **composición** es que el justificante no puede existir sin su factura.

### G. Museo y exposición

![Ejercicio 2. Relaciones y multiplicidades g](../img/ejercicio02-g.png)

[Código PlantUML](../diagramas/ejercicio02-g.puml)

Volved a leer el apartado A. Allí decía «como máximo, a una biblioteca». Aquí dice «en un único museo». Esa pequeña diferencia cambia la multiplicidad. Junto a `Museo` ponemos `1`, aunque la exposición pueda trasladarse. Un museo puede no tener exposiciones o tener varias (`0..*`).

Yo lo representaría mediante una **asociación**, ya que el museo organiza la exposición. También se podría justificar una agregación si se plantea la exposición como parte de la programación del museo.

### H. Pedido y línea de pedido

![Ejercicio 2. Relaciones y multiplicidades h](../img/ejercicio02-h.png)

[Código PlantUML](../diagramas/ejercicio02-h.puml)

Es una **composición**. Cada línea pertenece a un único pedido (`1`) y desaparece al eliminarlo. El enunciado limita el número de líneas a diez y exige al menos una. Por tanto, junto a `Linea` escribimos `1..10`.


En algunos casos, especialmente en los apartados A y G, podemos plantear diferentes tipos de relaciones. Lo importante es que la relación elegida sea coherente con el enunciado, que las multiplicidades sean correctas y que sepáis justificar vuestra decisión.


[Volver al índice](../README.md)
