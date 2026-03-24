public class MaquinaDeCafe {

    public Vaso vasosPequeno;
    public Vaso vasosMediano;
    public Vaso vasosGrande;

    private Cafetera cafetera;
    private Azucarero azucarero;

    public void setVasosPequeno(Vaso vaso) {
        this.vasosPequeno = vaso;
    }

    public void setVasosMediano(Vaso vaso) {
        this.vasosMediano = vaso;
    }

    public void setVasosGrande(Vaso vaso) {
        this.vasosGrande = vaso;
    }

    public void setCafetera(Cafetera cafetera) {
        this.cafetera = cafetera;
    }

    public void setAzucarero(Azucarero azucarero) {
        this.azucarero = azucarero;
    }

    public Cafetera getCafetera() {
        return cafetera;
    }

    public Azucarero getAzucarero() {
        return azucarero;
    }

    public Vaso getTipoDeVaso(String tipo) {

        if (tipo.equalsIgnoreCase("pequeno")) {
            return vasosPequeno;
        }

        if (tipo.equalsIgnoreCase("mediano")) {
            return vasosMediano;
        }

        if (tipo.equalsIgnoreCase("grande")) {
            return vasosGrande;
        }

        return null;
    }

    public String getVasoDeCafe(Vaso vaso, int cantidadVasos, int cantidadAzucar) {

        if (!vaso.hasVasos(cantidadVasos)) {
            return "No hay Vasos";
        }

        if (!cafetera.hasCafe(vaso.getContenido())) {
            return "No hay Cafe";
        }

        if (!azucarero.hasAzucar(cantidadAzucar)) {
            return "No hay Azucar";
        }

        vaso.giveVasos(cantidadVasos);
        cafetera.giveCafe(vaso.getContenido());
        azucarero.giveAzucar(cantidadAzucar);

        return "Felicitaciones";
    }
}