# Ejercicio 1. De Java a UML

Representa la siguiente clase mediante un diagrama de clases UML. Incluye los atributos, el constructor y los métodos, respetando la visibilidad, los parámetros y los tipos de retorno.

Código de partida: [EntradaCine.java](../src/ejercicio01/EntradaCine.java).

```java
public class EntradaCine {
    private String pelicula;
    private int numeroButaca;
    private double precio;
    private boolean utilizada;

    public EntradaCine(String pelicula, int numeroButaca,
                       double precio) {
        this.pelicula = pelicula;
        this.numeroButaca = numeroButaca;
        this.precio = precio;
        this.utilizada = false;
    }

    public boolean validar() {
        if (utilizada) {
            return false;
        }
        utilizada = true;
        return true;
    }

    public void aplicarDescuento(double porcentaje) {
        precio = calcularPrecioFinal(porcentaje);
    }

    private double calcularPrecioFinal(double porcentaje) {
        return precio - precio * porcentaje / 100;
    }

    public double consultarPrecio() {
        return precio;
    }
}
```

## Resolución

Inserta aquí la fotografía del diagrama realizado en papel.

[Volver al índice](../README.md)
