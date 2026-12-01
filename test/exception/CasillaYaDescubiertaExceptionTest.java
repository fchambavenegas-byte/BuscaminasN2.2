package exception;

public class CasillaYaDescubiertaExceptionTest {

    public static void main(String[] args) {
        deberiaCrearExcepcionConMensajePersonalizado();
        System.out.println("CasillaYaDescubiertaExceptionTest paso todas las validaciones.");
    }

    static void deberiaCrearExcepcionConMensajePersonalizado() {
        String mensajeEsperado = "Esa casilla ya fue descubierta.";
        CasillaYaDescubiertaException ex = null;

        try {
            throw new CasillaYaDescubiertaException(mensajeEsperado);
        } catch (CasillaYaDescubiertaException e) {
            ex = e;
        }


        assert ex != null : "Debio lanzar CasillaYaDescubiertaException";
        assert mensajeEsperado.equals(ex.getMessage()) : "El mensaje no coincide";
    }
}