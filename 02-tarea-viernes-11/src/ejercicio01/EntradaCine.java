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
