package persistence;

import model.Jugador;
import model.Tablero;

import java.io.File;

public class GestorPartidaTest {

    public static void main(String[] args) {
        deberiaGuardarYCargarPartidaCorrectamente();
        System.out.println("GestorPartidaTest paso todas las validaciones.");
    }

    static void deberiaGuardarYCargarPartidaCorrectamente() {
        String rutaArchivo = "test_partida_buscaminas.dat";
        File archivo = new File(rutaArchivo);

        try {
            GestorPartida gestor = new GestorPartida();
            Tablero tablero = new Tablero();
            tablero.revelarCasilla(0, 0);

            Jugador jugador = new Jugador("Israel");
            jugador.incrementarMovimientos();

            gestor.guardarPartida(rutaArchivo, tablero, jugador);
            GestorPartida.EstadoJuego estado = gestor.cargarPartida(rutaArchivo);

            assert estado != null : "El estado cargado no deberia ser null";
            assert estado.getJugador() != null : "El jugador cargado no deberia ser null";
            assert "Israel".equals(estado.getJugador().getNombre()) : "Nombre del jugador incorrecto";
            assert estado.getJugador().getMovimientos() == 1 : "Movimientos incorrectos";
            assert estado.getTablero().getCasilla(0, 0).isDescubierta() == tablero.getCasilla(0, 0).isDescubierta()
                    : "Estado de casilla (0,0) distinto";
        } catch (Exception e) {
            throw new AssertionError("Fallo al guardar o cargar partida: " + e.getMessage(), e);
        } finally {
            if (archivo.exists()) {
                archivo.delete();
            }
        }
    }
}