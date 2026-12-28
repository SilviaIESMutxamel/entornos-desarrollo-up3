# Ejercicio 9. Gestión de un blog

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio09.md)

En este ejercicio es fácil dibujar la herencia entre `Autor` y `Editor` y darlo por terminado. Volved a leer la última frase del enunciado. ¿Dónde habéis indicado quién supervisa a cada autor?

![Ejercicio 9. Gestión de un blog](../img/ejercicio09.png)

[Código PlantUML](../diagramas/ejercicio09.puml)

He colocado el login y la contraseña en `Usuario`. El administrador registra usuarios, el editor publica entradas y el visitante puede comentarlas.

Entre `Autor` y `Editor` he dibujado **dos relaciones**. La herencia indica que un autor es un tipo de editor. Por eso ya dispone de `publicarEntrada()` y solo he añadido `crearEntrada()`. La asociación indica qué editor supervisa a cada autor. He supuesto que un editor puede supervisar a varios autores o a ninguno y que un autor no puede supervisarse a sí mismo.

El enunciado deja algunos detalles abiertos. En mi propuesta, una entrada puede estar en borrador, de ahí el `0..1` junto al editor que la publica. También he permitido que haya entradas sin autor registrado, por ejemplo, si se han importado de un blog anterior. Si habéis supuesto que todas se crean dentro de la aplicación y siempre consta su autor, podéis poner `1` junto a `Autor` y explicarlo.

He añadido la clase `Comentario` para guardar el texto y saber quién lo ha escrito y a qué entrada corresponde. Cada comentario tiene un único visitante y una única entrada. Una entrada puede no haber recibido comentarios y un visitante puede no haber escrito ninguno.

[Volver al índice](../README.md)
