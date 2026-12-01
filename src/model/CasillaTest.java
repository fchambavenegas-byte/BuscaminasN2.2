package model;

public class CasillaTest {

    public static void main(String[] args) {
        deberiaInicializarCasillaEnEstadoBase();
        deberiaAlternarMarcaSoloSiNoEstaDescubierta();
        deberiaRevelarCasillaSoloSiNoEstaMarcada();
        System.out.println("CasillaTest paso todas las validaciones.");
    }

    static void deberiaInicializarCasillaEnEstadoBase() {
        Casilla casilla = new Casilla();

        assert !casilla.tieneMina() : "No deberia iniciar con mina";
        assert !casilla.isDescubierta() : "No deberia iniciar descubierta";
        assert !casilla.isMarcada() : "No deberia iniciar marcada";
        assert casilla.getMinasAdyacentes() == 0 : "Minas adyacentes deberia ser 0";
    }

    static void deberiaAlternarMarcaSoloSiNoEstaDescubierta() {
        Casilla casilla = new Casilla();

        casilla.alternarMarca();
        assert casilla.isMarcada() : "Deberia quedar marcada";

        casilla.alternarMarca();
        assert !casilla.isMarcada() : "Deberia desmarcarse";

        casilla.revelar();
        casilla.alternarMarca();
        assert !casilla.isMarcada() : "No deberia marcarse si ya esta descubierta";
    }

    static void deberiaRevelarCasillaSoloSiNoEstaMarcada() {
        Casilla casilla = new Casilla();

        casilla.setMarcada(true);
        casilla.revelar();
        assert !casilla.isDescubierta() : "No deberia descubrirse si esta marcada";

        casilla.setMarcada(false);
        casilla.revelar();
        assert casilla.isDescubierta() : "Deberia descubrirse al no estar marcada";
    }
}