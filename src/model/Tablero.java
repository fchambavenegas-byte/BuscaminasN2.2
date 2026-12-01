package model;

import exception.CasillaYaDescubiertaException;

import java.io.Serializable;
import java.util.Random;

public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private final Casilla[][] casillas;
    private transient Random random;

    public Tablero() {
        this.casillas = new Casilla[FILAS][COLUMNAS];
        this.random = new Random();
        inicializarTablero();
        colocarMinas();
        calcularMinasAdyacentes();
    }

    private void inicializarTablero() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {
                casillas[fila][col] = new Casilla();
            }
        }
    }

    private void colocarMinas() {
        if (this.random == null) {
            this.random = new Random();
        }
        int minasColocadas = 0;
        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(FILAS);
            int col = random.nextInt(COLUMNAS);
            if (!casillas[fila][col].tieneMina()) {
                casillas[fila][col].setTieneMina(true);
                minasColocadas++;
            }
        }
    }

    public void calcularMinasAdyacentes() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {
                if (!casillas[fila][col].tieneMina()) {
                    casillas[fila][col].setMinasAdyacentes(contarMinasAlrededor(fila, col));
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int col) {
        int contador = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc) && casillas[nf][nc].tieneMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    public boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < FILAS && col >= 0 && col < COLUMNAS;
    }

    public Casilla getCasilla(int fila, int col) {
        return casillas[fila][col];
    }

    public boolean revelarCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del rango del tablero.");
        }
        Casilla actual = casillas[fila][col];
        if (actual.isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla ya fue descubierta.");
        }
        if (actual.isMarcada()) {
            return false;
        }

        actual.revelar();

        if (!actual.tieneMina() && actual.getMinasAdyacentes() == 0) {
            revelarVecinosEnCascada(fila, col);
        }
        return true;
    }

    private void revelarVecinosEnCascada(int fila, int col) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc)) {
                    Casilla vecina = casillas[nf][nc];
                    if (!vecina.isDescubierta() && !vecina.isMarcada()) {
                        vecina.revelar();
                        if (!vecina.tieneMina() && vecina.getMinasAdyacentes() == 0) {
                            revelarVecinosEnCascada(nf, nc);
                        }
                    }
                }
            }
        }
    }

    public boolean todasLasCasillasSegurasDescubiertas() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {
                Casilla c = casillas[fila][col];
                if (!c.tieneMina() && !c.isDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }
}
