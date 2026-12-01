package persistence;

import model.Jugador;
import model.Tablero;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class GestorPartida {

    public static class EstadoJuego implements Serializable {
        private final Tablero tablero;
        private final Jugador jugador;

        public EstadoJuego(Tablero tablero, Jugador jugador) {
            this.tablero = tablero;
            this.jugador = jugador;
        }

        public Tablero getTablero() {
            return tablero;
        }

        public Jugador getJugador() {
            return jugador;
        }
    }

    public void guardarPartida(String rutaArchivo, Tablero tablero, Jugador jugador) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            salida.writeObject(new EstadoJuego(tablero, jugador));
        }
    }

    public EstadoJuego cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            return (EstadoJuego) entrada.readObject();
        }
    }
}