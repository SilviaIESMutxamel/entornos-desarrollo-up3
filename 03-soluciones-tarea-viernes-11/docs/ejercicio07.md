# Ejercicio 7. De UML a Java

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio07.md)

Antes de empezar a programar, fijaos en los símbolos que aparecen junto a los atributos. En `Producto`, el nombre es privado (`-`) y el precio base es protegido (`#`). Esto permite que las dos subclases utilicen directamente `precioBase` para hacer sus cálculos.

![Ejercicio 7. De UML a Java](../img/ejercicio07.png)

[Código PlantUML](../diagramas/ejercicio07.puml)

Si el teclado cuesta 100 € y el envío son 8 €, el resultado debe ser **108 €**. Para el producto digital, el descuento es de 10 € y el precio final se queda en **90 €**.

### Producto.java

[Archivo Java](../src/ejercicio07/Producto.java)

```java
package ejercicio07;

public abstract class Producto {
    private String nombre;
    protected double precioBase;

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public abstract double calcularPrecio();

    public void mostrarDatos() {
        System.out.printf(java.util.Locale.ROOT, "%s: %.2f EUR%n",
                nombre, calcularPrecio());
    }
}
```

### ProductoFisico.java

[Archivo Java](../src/ejercicio07/ProductoFisico.java)

```java
package ejercicio07;

public class ProductoFisico extends Producto {
    private double costeEnvio;

    public ProductoFisico(String nombre, double precioBase, double costeEnvio) {
        super(nombre, precioBase);
        this.costeEnvio = costeEnvio;
    }

    @Override
    public double calcularPrecio() {
        return precioBase + costeEnvio;
    }
}
```

### ProductoDigital.java

[Archivo Java](../src/ejercicio07/ProductoDigital.java)

```java
package ejercicio07;

public class ProductoDigital extends Producto {
    private static final double DESCUENTO = 0.10;
    private double tamanoGB;

    public ProductoDigital(String nombre, double precioBase, double tamanoGB) {
        super(nombre, precioBase);
        this.tamanoGB = tamanoGB;
    }

    @Override
    public double calcularPrecio() {
        return precioBase * (1 - DESCUENTO);
    }
}
```

### Main.java

[Archivo Java](../src/ejercicio07/Main.java)

```java
package ejercicio07;

public class Main {
    public static void main(String[] args) {
        Producto fisico = new ProductoFisico("Teclado", 100, 8);
        Producto digital = new ProductoDigital("Manual digital", 100, 2.5);

        fisico.mostrarDatos();
        digital.mostrarDatos();
    }
}
```

Si tenéis instalado el JDK, podéis probarlo desde la carpeta del solucionario con estos comandos.

```bash
javac -d out src/ejercicio07/*.java
java -cp out ejercicio07.Main
```

Esta es la salida que deberíais obtener.

```text
Teclado: 108.00 EUR
Manual digital: 90.00 EUR
```

### ¿Dónde hemos aplicado Clean Code?

1. En `Producto` hemos escrito `mostrarDatos()` una sola vez. Si mañana queremos cambiar la forma de mostrar el precio, solo tendremos que modificar ese método.
2. En `ProductoDigital`, la constante `DESCUENTO` permite identificar qué representa el valor `0.10`. Si cambia el porcentaje, sabemos dónde modificarlo.
3. En las dos subclases, `calcularPrecio()` se encarga del cálculo y devuelve el importe. Al separar el cálculo de la salida por pantalla, podemos comprobar el resultado sin tener que leer lo que aparece en la consola.

Fijaos en `Main`. Llamamos a `mostrarDatos()` de la misma forma en los dos casos. ¿Cómo sabe qué precio tiene que mostrar? Al ejecutar `calcularPrecio()`, Java utiliza la implementación que corresponde al objeto que hemos creado. Ahí tenéis un ejemplo de polimorfismo.

[Ver el diagrama original del enunciado](../img/enunciado07.png)

[Volver al índice](../README.md)
