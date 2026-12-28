# Ejercicio 4. Plataforma de formación

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio04.md)

He agrupado en `Usuario` el nombre, el correo, la contraseña y el método `iniciarSesion()`. Como en la plataforma solo vamos a dar de alta administradores, profesores y estudiantes, he optado por hacerla abstracta. Aunque el enunciado no lo exige expresamente, considero que es la opción más adecuada, ya que no necesitamos crear objetos de tipo `Usuario` directamente.

![Ejercicio 4. Plataforma de formación](../img/ejercicio04.png)

[Código PlantUML](../diagramas/ejercicio04.puml)

Cada curso lo crea un único profesor. Si acabamos de dar de alta a un profesor, puede que todavía no haya creado ningún curso. Por eso aparece un `1` junto a `Profesor` y un `0..*` junto a `Curso`.

Con la matrícula podemos encontrarnos las dos situaciones. Puede haber estudiantes sin matricular y cursos sin alumnos. Además, un estudiante puede apuntarse a varios cursos y en un curso puede haber varios estudiantes. De ahí el `0..*` en ambos extremos.

¿Qué ocurre si eliminamos un curso? Desaparecen sus temas, pero los estudiantes siguen dados de alta en la plataforma. Esa es la diferencia entre la composición con `Tema` y la asociación con `Estudiante`. Cada curso debe tener al menos un tema.

### ¿Y si varios profesores imparten el mismo curso?

Si habéis cambiado el `1` junto a `Profesor` por `1..*` para representar quién imparte el curso, habéis recogido el requisito de que haya al menos un profesor.

Ahora bien, ¿tiene que impartirlo necesariamente quien lo ha creado? El enunciado no lo dice. Si queremos saber ambas cosas, podemos mantener las dos relaciones.

![Ejercicio 4. Plataforma de formación ampliacion](../img/ejercicio04-ampliacion.png)

[Código PlantUML](../diagramas/ejercicio04-ampliacion.puml)

Por ejemplo, puedo crear un curso en Aules y que después lo impartamos dos profesores. El curso sigue teniendo una única persona creadora.

[Volver al índice](../README.md)
