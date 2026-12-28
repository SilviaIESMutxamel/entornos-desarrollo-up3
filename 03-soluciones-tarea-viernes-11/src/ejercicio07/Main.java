package ejercicio07;

public class Main {
    public static void main(String[] args) {
        Producto fisico = new ProductoFisico("Teclado", 100, 8);
        Producto digital = new ProductoDigital("Manual digital", 100, 2.5);

        fisico.mostrarDatos();
        digital.mostrarDatos();
    }
}
