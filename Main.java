public class Main {
    public static void main(String[] args) {
        Visualizador visualizador = new Visualizador();
        Mazo mazo = new Mazo();
        mazo.barajar();
        Carta carta = mazo.quitarCarta(0);
        Posicion pos = new Posicion(50, 100);
        visualizador.carta(carta, pos);
    }
}