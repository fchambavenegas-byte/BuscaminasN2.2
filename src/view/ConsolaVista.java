package view;

import model.Casilla;
import model.Tablero;

public class ConsolaVista {

    public void mostrarTablero(Tablero tablero, boolean revelarMinas) {
        System.out.print("    ");
        for (int col = 1; col <= Tablero.COLUMNAS; col++) {
            System.out.printf(" %2d ", col);
        }
        System.out.println();

        imprimirLineaSeparadora(Tablero.COLUMNAS);

        for (int fila = 0; fila < Tablero.FILAS; fila++) {
            char letraFila = (char) ('A' + fila);
            System.out.printf(" %c  |", letraFila);

            for (int col = 0; col < Tablero.COLUMNAS; col++) {
                Casilla c = tablero.getCasilla(fila, col);
                System.out.printf(" %c |", obtenerSimbolo(c, revelarMinas));
            }
            System.out.println();
            imprimirLineaSeparadora(Tablero.COLUMNAS);
        }
    }

    private void imprimirLineaSeparadora(int columnas) {
        System.out.print("    +");
        for (int col = 0; col < columnas; col++) {
            System.out.print("---+");
        }
        System.out.println();
    }

    private char obtenerSimbolo(Casilla casilla, boolean revelarMinas) {
        if (revelarMinas && casilla.tieneMina()) {
            return 'X';
        }
        if (!casilla.isDescubierta()) {
            return casilla.isMarcada() ? 'F' : '#';
        }
        if (casilla.tieneMina()) {
            return 'X';
        }
        int adyacentes = casilla.getMinasAdyacentes();
        if (adyacentes == 0) {
            return 'V';
        }
        return (char) ('0' + adyacentes);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}