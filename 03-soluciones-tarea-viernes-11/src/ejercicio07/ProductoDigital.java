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
