import controller.JuegoController;
import persistence.GestorPartida;
import view.ConsolaVista;

public class Main {

    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        GestorPartida gestorPartida = new GestorPartida();
        JuegoController controller = new JuegoController(vista, gestorPartida);
        controller.iniciarJuego();
    }
}