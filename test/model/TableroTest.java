package model;

public class TableroTest {

    public static void main(String[] args) {
        deberiaColocarTotalMinasCorrecto();
        deberiaCalcularMinasAdyacentes();
        deberiaRevelarEnCascadaCasillasVacias();
        deberiaDetectarVictoriaCuandoNoQuedanSegurasSinDescubrir();
        System.out.println("TableroTest paso todas las validaciones.");
    }

    static void deberiaColocarTotalMinasCorrecto() {
        Tablero tablero = new Tablero();
        int minas = 0;

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (tablero.getCasilla(f, c).tieneMina()) {
                    minas++;
                }
            }
        }

        assert minas == Tablero.TOTAL_MINAS : "Total de minas incorrecto: " + minas;
    }

    static void deberiaCalcularMinasAdyacentes() {
        Tablero tablero = new Tablero();
        limpiarTablero(tablero);

        tablero.getCasilla(0, 1).setTieneMina(true);
        tablero.getCasilla(1, 0).setTieneMina(true);
        tablero.getCasilla(1, 1).setTieneMina(true);

        tablero.calcularMinasAdyacentes();

        assert tablero.getCasilla(0, 0).getMinasAdyacentes() == 3 : "Error en (0,0)";
        assert tablero.getCasilla(0, 2).getMinasAdyacentes() == 2 : "Error en (0,2)";
        assert tablero.getCasilla(2, 0).getMinasAdyacentes() == 2 : "Error en (2,0)";
    }

    static void deberiaRevelarEnCascadaCasillasVacias() {
        Tablero tablero = new Tablero();
        limpiarTablero(tablero);

        tablero.getCasilla(0, 5).setTieneMina(true);
        tablero.calcularMinasAdyacentes();
        tablero.revelarCasilla(0, 0);

        assert tablero.getCasilla(0, 0).isDescubierta() : "Deberia descubrir (0,0)";
        assert tablero.getCasilla(2, 2).isDescubierta() : "Deberia descubrir en cascada (2,2)";
        assert !tablero.getCasilla(0, 5).isDescubierta() : "No deberia descubrir la mina en (0,5)";
    }

    static void deberiaDetectarVictoriaCuandoNoQuedanSegurasSinDescubrir() {
        Tablero tablero = new Tablero();

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (!tablero.getCasilla(f, c).tieneMina()) {
                    tablero.getCasilla(f, c).setDescubierta(true);
                }
            }
        }

        assert tablero.todasLasCasillasSegurasDescubiertas() : "Deberia detectar victoria";
    }

    private static void limpiarTablero(Tablero tablero) {
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                tablero.getCasilla(f, c).setTieneMina(false);
                tablero.getCasilla(f, c).setDescubierta(false);
                tablero.getCasilla(f, c).setMarcada(false);
                tablero.getCasilla(f, c).setMinasAdyacentes(0);
            }
        }
    }
}