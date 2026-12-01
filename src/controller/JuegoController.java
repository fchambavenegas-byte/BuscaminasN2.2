package controller;

import exception.CasillaYaDescubiertaException;
import model.Casilla;
import model.Jugador;
import model.Tablero;
import persistence.GestorPartida;
import view.ConsolaVista;

import java.util.InputMismatchException;
import java.util.Scanner;

public class JuegoController {

    private static final String RUTA_GUARDADO = "partida_buscaminas.dat";

    private final ConsolaVista vista;
    private final GestorPartida gestorPartida;
    private final Scanner scanner;
    private Tablero tablero;
    private Jugador jugador;

    public JuegoController(ConsolaVista vista, GestorPartida gestorPartida) {
        this.vista = vista;
        this.gestorPartida = gestorPartida;
        this.scanner = new Scanner(System.in);
    }

    public void iniciarJuego() {
        vista.mostrarMensaje("=== BUSCAMINAS UPS ===");
        vista.mostrarMensaje("Ingresa tu nombre:");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            nombre = "Jugador";
        }

        if (preguntarCargarPartida()) {
            cargarPartidaExistente(nombre);
        } else {
            nuevaPartida(nombre);
        }

        buclePrincipal();
        scanner.close();
    }

    private boolean preguntarCargarPartida() {
        vista.mostrarMensaje("Deseas cargar la partida guardada? (S/N):");
        String respuesta = scanner.nextLine().trim().toUpperCase();
        return respuesta.equals("S") || respuesta.equals("SI");
    }

    private void cargarPartidaExistente(String nombreFallback) {
        try {
            GestorPartida.EstadoJuego estado = gestorPartida.cargarPartida(RUTA_GUARDADO);
            this.tablero = estado.getTablero();
            this.jugador = estado.getJugador();
            vista.mostrarMensaje("Partida cargada correctamente.");
        } catch (Exception e) {
            vista.mostrarMensaje("No se pudo cargar una partida previa. Se iniciara una nueva.");
            nuevaPartida(nombreFallback);
        }
    }

    private void nuevaPartida(String nombre) {
        this.tablero = new Tablero();
        this.jugador = new Jugador(nombre);
    }

    private void buclePrincipal() {
        boolean jugando = true;

        while (jugando) {
            vista.mostrarTablero(tablero, false);
            vista.mostrarMensaje("Jugador: " + jugador.getNombre() + " | Movimientos: " + jugador.getMovimientos());
            vista.mostrarMensaje("Acciones: [D] Descubrir | [M] Marcar/Desmarcar | [G] Guardar | [S] Salir");

            String accion = scanner.nextLine().trim().toUpperCase();
            if (accion.isEmpty()) {
                vista.mostrarMensaje("Entrada vacia. Intenta nuevamente.");
                continue;
            }

            switch (accion) {
                case "D":
                    jugando = procesarDescubrir();
                    break;
                case "M":
                    procesarMarcar();
                    break;
                case "G":
                    procesarGuardar();
                    break;
                case "S":
                    vista.mostrarMensaje("Saliendo del juego...");
                    jugando = false;
                    break;
                default:
                    vista.mostrarMensaje("Accion no valida. Usa D, M, G o S.");
                    break;
            }
        }
    }

    private boolean procesarDescubrir() {
        try {
            int[] coords = leerCoordenada();
            int fila = coords[0];
            int col = coords[1];

            tablero.revelarCasilla(fila, col);
            jugador.incrementarMovimientos();

            Casilla seleccionada = tablero.getCasilla(fila, col);
            if (seleccionada.tieneMina()) {
                vista.mostrarTablero(tablero, true);
                vista.mostrarMensaje("BOOM! Encontraste una mina. Has perdido la partida.");
                return false;
            }

            if (tablero.todasLasCasillasSegurasDescubiertas()) {
                vista.mostrarTablero(tablero, true);
                vista.mostrarMensaje("Felicidades, " + jugador.getNombre() + "! Descubriste todas las casillas seguras.");
                return false;
            }
        } catch (InputMismatchException e) {
            vista.mostrarMensaje("Error de formato: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            vista.mostrarMensaje("Coordenada fuera de rango: usa filas A-J y columnas 1-10.");
        } catch (CasillaYaDescubiertaException e) {
            vista.mostrarMensaje("Aviso: " + e.getMessage());
        }
        return true;
    }

    private void procesarMarcar() {
        try {
            int[] coords = leerCoordenada();
            int fila = coords[0];
            int col = coords[1];

            Casilla casilla = tablero.getCasilla(fila, col);
            if (casilla.isDescubierta()) {
                vista.mostrarMensaje("No puedes marcar o desmarcar una casilla ya descubierta.");
                return;
            }

            casilla.alternarMarca();
            jugador.incrementarMovimientos();
        } catch (InputMismatchException e) {
            vista.mostrarMensaje("Error de formato: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            vista.mostrarMensaje("Coordenada fuera de rango: usa filas A-J y columnas 1-10.");
        }
    }

    private void procesarGuardar() {
        try {
            gestorPartida.guardarPartida(RUTA_GUARDADO, tablero, jugador);
            vista.mostrarMensaje("Partida guardada con exito.");
        } catch (Exception e) {
            vista.mostrarMensaje("Error al guardar la partida: " + e.getMessage());
        }
    }

    private int[] leerCoordenada() {
        vista.mostrarMensaje("Ingresa coordenada (ejemplo A5):");
        String entrada = scanner.nextLine().trim().toUpperCase();

        if (entrada.length() < 2 || entrada.length() > 3) {
            throw new InputMismatchException("Formato invalido. Usa una letra y un numero (ej. A5 o J10).");
        }

        char letraFila = entrada.charAt(0);
        if (letraFila < 'A' || letraFila > 'Z') {
            throw new InputMismatchException("La coordenada debe comenzar con una letra (ej. A5).");
        }

        String parteNumero = entrada.substring(1);
        int numeroColumna;
        try {
            numeroColumna = Integer.parseInt(parteNumero);
        } catch (NumberFormatException ex) {
            throw new InputMismatchException("La columna debe ser un numero valido (1-10).");
        }

        int fila = letraFila - 'A';
        int col = numeroColumna - 1;

        if (!tablero.esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del tablero 10x10.");
        }

        return new int[]{fila, col};
    }
}