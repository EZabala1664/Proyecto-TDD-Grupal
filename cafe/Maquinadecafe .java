public class MaquinaDeCafe {

    private Cafetera cafe;
    private Vaso vasosPequeno;
    private Vaso vasosMediano;
    private Vaso vasosGrande;
    private Azucarero azucar;

    // ── Setters ──────────────────────────────────────────────────────────────

    public void setCafetera(Cafetera cafe) {
        this.cafe = cafe;
    }

    public void setVasosPequeno(Vaso vasosPequeno) {
        this.vasosPequeno = vasosPequeno;
    }

    public void setVasosMediano(Vaso vasosMediano) {
        this.vasosMediano = vasosMediano;
    }

    public void setVasosGrande(Vaso vasosGrande) {
        this.vasosGrande = vasosGrande;
    }

    public void setAzucarero(Azucarero azucar) {
        this.azucar = azucar;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public Cafetera getCafetera() {
        return cafe;
    }

    public Vaso getVasosPequeno() {
        return vasosPequeno;
    }

    public Vaso getVasosMediano() {
        return vasosMediano;
    }

    public Vaso getVasosGrande() {
        return vasosGrande;
    }

    public Azucarero getAzucarero() {
        return azucar;
    }

    // ── Business methods ─────────────────────────────────────────────────────

    /**
     * Devuelve el objeto Vaso según el tipo solicitado.
     * Tipos válidos: "pequeno", "mediano", "grande"
     */
    public Vaso getTipoDeVaso(String tipo) {
        switch (tipo.toLowerCase()) {
            case "pequeno": return vasosPequeno;
            case "mediano": return vasosMediano;
            case "grande":  return vasosGrande;
            default: return null;
        }
    }

    /**
     * Intenta dispensar un vaso de café con azúcar.
     *
     * @param vaso             el tipo de vaso seleccionado
     * @param cantidadVasos    cuántos vasos se solicitan (normalmente 1)
     * @param cantidadDeAzucar cucharadas de azúcar deseadas
     * @return mensaje de resultado: "Felicitaciones", "No hay Vasos",
     *         "No hay Cafe" o "No hay Azucar"
     */
    public String getVasoDeCafe(Vaso vaso, int cantidadVasos, int cantidadDeAzucar) {

        // 1. Verificar vasos
        if (!vaso.hasVasos(cantidadVasos)) {
            return "No hay Vasos";
        }

        // 2. Verificar café (Oz según contenido del vaso)
        int ozRequeridas = vaso.getContenido();
        if (!cafe.hasCafe(ozRequeridas)) {
            return "No hay Cafe";
        }

        // 3. Verificar azúcar
        if (!azucar.hasAzucar(cantidadDeAzucar)) {
            return "No hay Azucar";
        }

        // 4. Dispensar
        vaso.giveVasos(cantidadVasos);
        cafe.giveCafe(ozRequeridas);
        azucar.giveAzucar(cantidadDeAzucar);

        return "Felicitaciones";
    }
}