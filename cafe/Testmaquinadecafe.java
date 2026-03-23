import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestMaquinaDeCafe {

    Cafetera cafetera;
    Vaso vasosPequeno;
    Vaso vasosMediano;
    Vaso vasosGrande;
    Azucarero azucarero;
    MaquinaDeCafe maquinaDeCafe;

    @Before
    public void setUp() {
        cafetera = new Cafetera(50);
        vasosPequeno = new Vaso(5, 10); // 5 vasos, 10 Oz c/u (PDF dice 3 Oz pequeño; aquí se respeta el setUp del PDF)
        vasosMediano = new Vaso(5, 20);
        vasosGrande = new Vaso(5, 30);
        azucarero = new Azucarero(20);

        maquinaDeCafe = new MaquinaDeCafe();
        maquinaDeCafe.setCafetera(cafetera);
        maquinaDeCafe.setVasosPequeno(vasosPequeno);
        maquinaDeCafe.setVasosMediano(vasosMediano);
        maquinaDeCafe.setVasosGrande(vasosGrande);
        maquinaDeCafe.setAzucarero(azucarero);
    }

    // ── getTipoDeVaso ─────────────────────────────────────────────────────────

    @Test
    public void deberiaDevolverUnVasoPequeno() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");
        assertEquals(maquinaDeCafe.getVasosPequeno(), vaso);
    }

    @Test
    public void deberiaDevolverUnVasoMediano() {
        MaquinaDeCafe maquinaDeCafe = new MaquinaDeCafe();
        maquinaDeCafe.setVasosMediano(vasosMediano);

        Vaso vaso = maquinaDeCafe.getTipoDeVaso("mediano");
        assertEquals(maquinaDeCafe.getVasosMediano(), vaso);
    }

    @Test
    public void deberiaDevolverUnVasoGrande() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("grande");
        assertEquals(maquinaDeCafe.getVasosGrande(), vaso);
    }

    // ── getVasoDeCafe – mensajes de error ─────────────────────────────────────

    @Test
    public void deberiaDevolverNoHayVasos() {
        // El setUp tiene 5 vasos pequenos; pedimos 10 → no hay vasos
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        String resultado = maquinaDeCafe.getVasoDeCafe(vaso, 10, 2);

        assertEquals("No hay Vasos", resultado);
    }

    @Test
    public void deberiaDevolverNoHayCafe() {
        // Cafetera con solo 5 Oz; vaso pequeño requiere 10 Oz → no hay café
        cafetera = new Cafetera(5);
        maquinaDeCafe.setCafetera(cafetera);

        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        String resultado = maquinaDeCafe.getVasoDeCafe(vaso, 1, 2);

        assertEquals("No hay Cafe", resultado);
    }

    @Test
    public void deberiaDevolverNoHayAzucar() {
        // Azucarero con solo 2 cucharadas; pedimos 3 → no hay azúcar
        azucarero = new Azucarero(2);
        maquinaDeCafe.setAzucarero(azucarero);

        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        String resultado = maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        assertEquals("No hay Azucar", resultado);
    }

    // ── getVasoDeCafe – descuentos ────────────────────────────────────────────

    @Test
    public void deberiaRestarCafe() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno"); // 10 Oz

        maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        // Cafetera inicia en 50 Oz; se descuentan 10 Oz → quedan 40
        assertEquals(40, maquinaDeCafe.getCafetera().getCantidadCafe());
    }

    @Test
    public void deberiaRestarVaso() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        // Inicia en 5 vasos; se descuenta 1 → quedan 4
        assertEquals(4, maquinaDeCafe.getVasosPequeno().getCantidadVasos());
    }

    @Test
    public void deberiaRestarAzucar() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        // Inicia en 20 cucharadas; se descuentan 3 → quedan 17
        assertEquals(17, maquinaDeCafe.getAzucarero().getCantidadAzucar());
    }

    @Test
    public void deberiaDevolverFelicitaciones() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("pequeno");

        String resultado = maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        assertEquals("Felicitaciones", resultado);
    }
}