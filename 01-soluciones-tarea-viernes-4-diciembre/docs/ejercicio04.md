# Ejercicio 4. Diseño de un sistema completo

[Volver al índice](../README.md)

## Clases candidatas

- Abstracta: Videojuego.
- Concretas: VideojuegoDigital, VideojuegoFisico, Usuario, Pedido, LineaPedido y ListaFavoritos.
- Interfaz: Descargable.

## Relaciones

| Clases | Relación | Multiplicidades (en el mismo orden) |
| --- | --- | --- |
| Videojuego – VideojuegoDigital | Herencia | No procede |
| Videojuego – VideojuegoFisico | Herencia | No procede |
| VideojuegoDigital – Descargable | Realización | No procede |
| Usuario – Pedido | Asociación | 1 — 0..* |
| Pedido – LineaPedido | Composición | 1 — 1..* |
| LineaPedido – Videojuego | Asociación | 0..* — 1 |
| Usuario – ListaFavoritos | Asociación | 1 — 0..* |
| ListaFavoritos – Videojuego | Agregación | 0..* — 0..* |

## Diagrama completo

![Diagrama UML](../img/ejercicio04.png)

[Código PlantUML](../diagramas/ejercicio04.puml)

## Justificación

- Videojuego es abstracta porque no se pueden crear videojuegos genéricos y los atributos comunes no deben duplicarse.
- calcularPrecioFinal() es abstracto para que cada tipo defina su cálculo.
- Descargable es una interfaz porque representa una funcionalidad exclusiva, en este enunciado, de los videojuegos digitales.
- Pedido y LineaPedido se relacionan por composición: las líneas no existen independientemente del pedido.
- ListaFavoritos y Videojuego se relacionan por agregación: los videojuegos siguen existiendo si se elimina la lista. Una asociación también es válida si está justificada.

Los atributos y métodos se muestran en el diagrama. No se exige duplicar como atributo la referencia a Videojuego en LineaPedido, pues ya está representada mediante la asociación. Para los importes se admite BigDecimal además de double. No se especifica cómo se calcula el precio final de cada tipo, por lo que no se inventan fórmulas.

## Ampliación voluntaria

Se añade VideojuegoSuscripcion, con cuota mensual y fecha de renovación. Se aplica el principio abierto/cerrado (OCP): el diseño permite ampliar los tipos de videojuegos sin modificar innecesariamente los existentes.

![Diagrama UML](../img/ejercicio04-ampliacion.png)

[Código PlantUML](../diagramas/ejercicio04-ampliacion.puml)
