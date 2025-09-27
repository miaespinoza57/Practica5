import java.util.Random;

public class Carta {
    private int valor;
    private figura tipo;

    public enum figura {
        DIAMANTE, ESPADA, CORAZON, TREBOL
    }

    Random rand = new Random();

    public Carta(int valor, figura tipo) {
        this.valor = rand.nextInt(13) + 1;
        this.tipo = figura.values()[rand.nextInt(figura.values().length)];
    }

    @Override
    public String toString() {
        String valorStr;
        switch (valor) {
            case 1:
                valorStr = "A";
                break;
            case 11:
                valorStr = "J";
                break;
            case 12:
                valorStr = "Q";
                break;
            case 13:
                valorStr = "K";
                break;
            default:
                valorStr = String.valueOf(valor);
                break;
        }
        return valorStr + " de " + tipo;
    }

}
