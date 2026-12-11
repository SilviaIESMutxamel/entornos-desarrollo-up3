# Ejercicio 1. Validación de conocimientos

[Volver al índice](../README.md)

**1. ¿Qué diferencia existe entre una clase y un objeto? Pon un ejemplo.**

Una clase define atributos y métodos. Un objeto es una instancia concreta de esa clase. Por ejemplo, Coche es una clase y un Toyota rojo concreto es un objeto.

**2. ¿Puede una clase abstracta contener únicamente métodos concretos?**

Sí. No es obligatorio que tenga métodos abstractos. Lo que no se permite es instanciarla directamente.

**3. ¿Qué diferencia existe entre una clase abstracta y una interfaz?**

Una clase abstracta permite compartir estado y comportamiento. Una interfaz define un contrato de operaciones; en Java una clase puede implementar varias interfaces, pero solo heredar de una clase directamente.

**4. ¿Qué representan los símbolos de visibilidad +, -, # y ~?**

`+` pública; `-` privada; `#` protegida; `~` de paquete. En Java, protected permite también acceso desde el mismo paquete.

**5. ¿Puede una subclase acceder directamente a un atributo privado de su superclase?**

No. Puede hacerlo indirectamente mediante métodos accesibles de la superclase, si existen.

**6. ¿Qué diferencia existe entre agregación y composición?**

En la agregación las partes pueden existir independientemente del todo. En la composición las partes pertenecen exclusivamente al todo y su ciclo de vida está ligado a él.

**7. ¿Qué diferencia existe entre dependencia y realización de una interfaz?**

Una dependencia indica que una clase utiliza otra. La realización indica que una clase implementa el contrato de una interfaz.

**8. ¿Qué significan las multiplicidades 0..1, 0..* y 1..*?**

Cero o uno, cero o varios, y uno o varios, respectivamente.

**9. ¿Permite Java la herencia múltiple de clases? ¿Qué alternativas ofrece?**

No. Permite implementar varias interfaces y reutilizar comportamiento mediante composición.

**10. ¿Todos los sustantivos de un enunciado deben convertirse en clases? Pon un ejemplo.**

No. El nombre y precio de un producto pueden ser atributos de Producto.

**11. Escribe la firma UML de un método público que recibe una cantidad de dinero y devuelve el saldo actualizado.**

`+ actualizarSaldo(cantidad: double): double` (también es válido BigDecimal).

**12. Un programador propone que Coche herede de Motor para reutilizar sus métodos. ¿Es correcto? ¿Qué alternativa propondrías?**

No. Un coche tiene un motor, no es un motor. Una agregación es adecuada si el motor puede existir por separado; una composición requiere justificar la dependencia de ciclo de vida.
