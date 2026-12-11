# Ejercicio 6. Reflexión final

[Volver al índice](../README.md)

**1. ¿Por qué Videojuego es abstracta?**

Porque no se permiten videojuegos genéricos y permite reunir los atributos comunes.

**2. ¿Por qué Descargable es una interfaz?**

Porque representa una funcionalidad, no un tipo de videojuego.

**3. ¿Qué relación existe entre Pedido y LineaPedido?**

Composición. Cada pedido tiene una o varias líneas y cada línea pertenece a un único pedido.

```plantuml
Pedido "1" *-- "1..*" LineaPedido
```

**4. ¿Por qué ListaFavoritos y Videojuego no deben relacionarse mediante composición?**

Porque un videojuego puede estar en varias listas y sigue existiendo aunque se eliminen.

**5. ¿Qué modificarías si un pedido pudiera pertenecer a varios usuarios?**

La multiplicidad del extremo Usuario pasa a 1..*, suponiendo que todo pedido debe seguir perteneciendo al menos a un usuario.

```plantuml
Usuario "1..*" -- "0..*" Pedido
```

**6. ¿Qué aspecto mejorable habéis detectado al revisar el otro diagrama?**

Debe responderse a partir de las observaciones reales del ejercicio 5.
