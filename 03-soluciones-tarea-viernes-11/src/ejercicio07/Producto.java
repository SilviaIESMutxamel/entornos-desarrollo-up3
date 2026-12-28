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
