import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazo {
    private List<Carta> cartas;
    private List<Carta> pilaNoRepartidas;

    public Mazo() {
        cartas = new ArrayList<>();
        pilaNoRepartidas = new ArrayList<>();
        inicializarMazo();
    }

    private void inicializarMazo() {
        cartas.clear();
        pilaNoRepartidas.clear();

        for (Carta.figura tipo : Carta.figura.values()) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas.add(new Carta(valor, tipo));
            }
        }
        pilaNoRepartidas.addAll(cartas);
    }

    public void restablecerMazo() {
        inicializarMazo();
    }

    public void barajar() {
        Collections.shuffle(pilaNoRepartidas);
    }

    public List<List<Carta>> repartir(int numJugadores, int cartasPorJugador) {
        List<List<Carta>> manos = new ArrayList<>();

        for (int i = 0; i < numJugadores; i++) {
            manos.add(new ArrayList<>());
        }

        for (int c = 0; c < cartasPorJugador; c++) {
            for (int j = 0; j < numJugadores; j++) {
                if (!pilaNoRepartidas.isEmpty()) {
                    manos.get(j).add(pilaNoRepartidas.remove(0));
                }
            }
        }
        return manos;
    }

    // Agregar carta a la pila de no repartidas
    public void agregarCarta(Carta carta) {
        pilaNoRepartidas.add(carta);
    }

    // Quitar carta de la pila de no repartidas
    public Carta quitarCarta(int indice) {
        if (indice >= 0 && indice < pilaNoRepartidas.size()) {
            return pilaNoRepartidas.remove(indice);
        }
        return null;
    }

    public int cartasRestantes() {
        return pilaNoRepartidas.size();
    }
}
