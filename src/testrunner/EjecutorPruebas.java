package testrunner;

import exception.CasillaYaDescubiertaException;
import model.Jugador;
import model.Tablero;
import persistence.GestorPartida;

import java.io.File;

public class EjecutorPruebas {

    public static void main(String[] args) throws CasillaYaDescubiertaException {
        probarTotalMinas();
        probarCalculoAdyacentes();
        probarCascadaVacias();
        probarVictoria();
        probarExcepcionCasillaDescubierta();
        probarPersistencia();
        System.out.println("Todas las pruebas pasaron correctamente.");
    }

    private static void probarTotalMinas() {
        Tablero tablero = new Tablero();
        int minas = 0;
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (tablero.getCasilla(f, c).tieneMina()) {
                    minas++;
                }
            }
        }
        assert minas == Tablero.TOTAL_MINAS : "Se esperaban " + Tablero.TOTAL_MINAS + " minas y hubo " + minas;
    }

    private static void probarCalculoAdyacentes() {
        Tablero tablero = new Tablero();
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                tablero.getCasilla(f, c).setTieneMina(false);
                tablero.getCasilla(f, c).setMinasAdyacentes(0);
            }
        }
        tablero.getCasilla(0, 1).setTieneMina(true);
        tablero.getCasilla(1, 0).setTieneMina(true);
        tablero.getCasilla(1, 1).setTieneMina(true);

        tablero.calcularMinasAdyacentes();

        assert tablero.getCasilla(0, 0).getMinasAdyacentes() == 3 : "Error en (0,0)";
        assert tablero.getCasilla(0, 2).getMinasAdyacentes() == 2 : "Error en (0,2)";
        assert tablero.getCasilla(2, 0).getMinasAdyacentes() == 2 : "Error en (2,0)";
    }

    private static void probarCascadaVacias() throws CasillaYaDescubiertaException {
        Tablero tablero = new Tablero();
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                tablero.getCasilla(f, c).setTieneMina(false);
                tablero.getCasilla(f, c).setDescubierta(false);
                tablero.getCasilla(f, c).setMinasAdyacentes(0);
            }
        }
        tablero.getCasilla(0, 5).setTieneMina(true);
        tablero.calcularMinasAdyacentes();

        tablero.revelarCasilla(0, 0);

        assert tablero.getCasilla(0, 0).isDescubierta() : "Debería descubrir (0,0)";
        assert tablero.getCasilla(2, 2).isDescubierta() : "Debería revelar en cascada (2,2)";
        assert !tablero.getCasilla(0, 5).isDescubierta() : "No debería descubrir la mina en (0,5)";
    }

    private static void probarVictoria() {
        Tablero tablero = new Tablero();
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (!tablero.getCasilla(f, c).tieneMina()) {
                    tablero.getCasilla(f, c).setDescubierta(true);
                }
            }
        }
        assert tablero.todasLasCasillasSegurasDescubiertas() : "Debería detectar victoria";
    }

    private static void probarExcepcionCasillaDescubierta() {
        Tablero tablero = new Tablero();
        tablero.getCasilla(0, 0).setDescubierta(true);
        boolean lanzoExcepcion = false;
        try {
            tablero.revelarCasilla(0, 0);
        } catch (CasillaYaDescubiertaException ex) {
            lanzoExcepcion = true;
        }
        assert lanzoExcepcion : "No lanzó CasillaYaDescubiertaException al descubrir una casilla ya abierta";
    }

    private static void probarPersistencia() {
        String ruta = "prueba_buscaminas.dat";
        File archivo = new File(ruta);
        try {
            GestorPartida gestor = new GestorPartida();
            Tablero tablero = new Tablero();
            tablero.revelarCasilla(0, 0);

            Jugador jugador = new Jugador("Israel");
            jugador.incrementarMovimientos();

            gestor.guardarPartida(ruta, tablero, jugador);
            GestorPartida.EstadoJuego estado = gestor.cargarPartida(ruta);

            assert estado != null : "Estado cargado es null";
            assert "Israel".equals(estado.getJugador().getNombre()) : "Nombre distinto";
            assert estado.getJugador().getMovimientos() == 1 : "Movimientos distintos";
            assert estado.getTablero().getCasilla(0, 0).isDescubierta() == tablero.getCasilla(0, 0).isDescubierta() : "Estado de casilla distinto";
        } catch (Exception e) {
            throw new AssertionError("Falló la persistencia: " + e.getMessage(), e);
        } finally {
            if (archivo.exists()) {
                archivo.delete();
            }
        }
    }
}