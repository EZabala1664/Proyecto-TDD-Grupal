public class Cafetera {

    private int cantidadCafe; // Oz de café disponibles

    public Cafetera(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public void setCantidadDeCafe(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public int getCantidadCafe() {
        return cantidadCafe;
    }

    /**
     * Verifica si hay suficiente café (en Oz) disponible.
     */
    public boolean hasCafe(int cantidad) {
        return this.cantidadCafe >= cantidad;
    }

    /**
     * Entrega (descuenta) la cantidad de café indicada.
     */
    public void giveCafe(int cantidad) {
        this.cantidadCafe -= cantidad;
    }
}