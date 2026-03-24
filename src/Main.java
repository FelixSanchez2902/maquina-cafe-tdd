public class Main {

    public static void main(String[] args) {

        Vaso pequeno = new Vaso(5,3);
        Vaso mediano = new Vaso(5,5);
        Vaso grande = new Vaso(5,7);

        Cafetera cafetera = new Cafetera(50);
        Azucarero azucarero = new Azucarero(20);

        MaquinaDeCafe maquina = new MaquinaDeCafe();

        maquina.setVasosPequeno(pequeno);
        maquina.setVasosMediano(mediano);
        maquina.setVasosGrande(grande);

        maquina.setCafetera(cafetera);
        maquina.setAzucarero(azucarero);

        Vaso vaso = maquina.getTipoDeVaso("pequeno");

        String resultado = maquina.getVasoDeCafe(vaso,1,2);

        System.out.println(resultado);

        System.out.println("Nueva funcionalidad");
    }
}