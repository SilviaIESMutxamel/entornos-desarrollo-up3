# Ejercicio 8. Tienda online

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio08.md)

Empezad por localizar los dos rombos negros del diagrama. Los dos están junto a `Customer`. ¿Qué ocurriría con los pedidos si diésemos de baja al cliente y eliminásemos su objeto?

![Ejercicio 8. Tienda online](../img/ejercicio08.png)

[Código PlantUML](../diagramas/ejercicio08.puml)

`User` recoge el nombre de acceso, la contraseña, el correo y la operación `doLogin()`. De esta clase heredan `Customer` y `Administrator`.

El cliente tiene además un teléfono y puede actualizar su perfil, añadir productos al carrito y confirmar pedidos. El administrador puede añadir, eliminar y modificar productos. Las flechas discontinuas de ambas clases hacia `Product` representan dependencias.

De cada producto conocemos el identificador, la marca, el modelo y el precio. Podemos consultar su información con `showInfo()`. El carrito permite mostrar y vaciar su contenido. Cada pedido tiene un identificador y puede mostrarse y enviarse al cliente.

### ¿Puede estar vacío el carrito? ¿Y el pedido?

Cada cliente tiene un único carrito y cada carrito pertenece a un solo cliente. Podemos vaciarlo porque junto a `Product` aparece `0..*`. Un producto también puede estar en varios carritos o en ninguno.

Un cliente puede tener tantos pedidos como quiera o no haber hecho todavía ninguno. Cada pedido pertenece a un único cliente y **debe incluir al menos un producto** (`1..*`). Un producto puede figurar en varios pedidos o en ninguno.

### ¿Qué cambiaría del diagrama?

Al eliminar el carrito, los productos siguen en el catálogo. Fijaos en el rombo blanco. En cambio, según las composiciones que aparecen en el dibujo, al eliminar al cliente desaparecerían tanto su carrito como sus pedidos.

Yo revisaría esta última relación. Si quiero consultar las ventas del curso pasado, me interesa poder recuperar también los pedidos de los clientes que ya se han dado de baja. Para conservarlos, utilizaría una asociación y permitiría que un pedido se quedase sin cliente asociado (`0..1` junto a `Customer`), o mantendría al cliente registrado como inactivo.

Añadiría también una clase `LineaPedido` para guardar la cantidad y el precio que se pagó en su momento. Si hoy cambia el precio de un producto, el importe del pedido de ayer debería seguir siendo el mismo.

[Ver el diagrama original del enunciado](../img/enunciado08.png)

[Volver al índice](../README.md)
