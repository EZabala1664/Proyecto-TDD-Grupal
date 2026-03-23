public class Azucarero {

    private int cantidadDeAzucar; // cucharadas

    public Azucarero(int cantidadDeAzucar) {
        this.cantidadDeAzucar = cantidadDeAzucar;
    }

    public void setCantidadDeAzucar(int cantidadDeAzucar) {
        this.cantidadDeAzucar = cantidadDeAzucar;
    }

    public int getCantidadAzucar() {
        return cantidadDeAzucar;
    }

    /**
     * Verifica si hay suficiente azúcar disponible.
     */
    public boolean hasAzucar(int cantidad) {
        return this.cantidadDeAzucar >= cantidad;
    }

    /**
     * Entrega (descuenta) la cantidad de azúcar indicada.
     */
    public void giveAzucar(int cantidad) {
        this.cantidadDeAzucar -= cantidad;
    }
}