public class Vaso {

    private int cantidadVasos;
    private int contenido; // Oz de café

    public Vaso(int cantidadVasos, int contenido) {
        this.cantidadVasos = cantidadVasos;
        this.contenido = contenido;
    }

    public void setCantidadVasos(int cantidadVasos) {
        this.cantidadVasos = cantidadVasos;
    }

    public int getCantidadVasos() {
        return cantidadVasos;
    }

    public void setContenido(int contenido) {
        this.contenido = contenido;
    }

    public int getContenido() {
        return contenido;
    }

    /**
     * Verifica si hay suficientes vasos disponibles.
     */
    public boolean hasVasos(int cantidad) {
        return this.cantidadVasos >= cantidad;
    }

    /**
     * Entrega (descuenta) la cantidad de vasos indicada.
     */
    public void giveVasos(int cantidad) {
        this.cantidadVasos -= cantidad;
    }
}