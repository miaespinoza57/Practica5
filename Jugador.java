import java.util.List;
import java.util.ArrayList;

public class Jugador {
    public String nombre;
    private List<Carta> mano;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
    }

    public void asignarCartas(List<Carta> cartas) {
        if (cartas != null) {
            mano.addAll(cartas);
        }
    }

    public List<Carta> asignarCartasYObtenerMano(List<Carta> cartas) {
        if (cartas != null) {
            mano.addAll(cartas);
        }
        return mano;
    }

    public Carta quitarCarta(int indice) {
        if (indice >= 0 && indice < mano.size()) {
            return mano.remove(indice);
        }
        return null;
    }

    public boolean quitarCarta(Carta carta) {
        if (carta == null)
            return false;
        return mano.remove(carta);
    }

    public List<Carta> getMano() {
        return new ArrayList<>(mano);
    }

    @Override
    public String toString() {
        return "Jugador: " + nombre + " | Cartas: " + mano;
    }
}
