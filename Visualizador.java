//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import Carta.Figura;
import java.awt.Rectangle;

public class Visualizador {
    private Canvas canvas = Canvas.getCanvas();

    public void carta(Carta c, Posicion p) {
        int ancho = 60;
        int alto = 90;
        Rectangle rect = new Rectangle(p.getX(), p.getY(), ancho, alto);
        this.canvas.draw(new Object(), "white", rect);
        Rectangle borde = new Rectangle(p.getX(), p.getY(), ancho, alto);
        this.canvas.draw(new Object(), "outline", borde);
        String colorTexto = c.getTipo() != Figura.CORAZON && c.getTipo() != Figura.DIAMANTE ? "black" : "red";
        String valorStr = c.toString().split(" ")[0];
        String simbolo = this.getSimbolo(c.getTipo());
        this.canvas.drawString(valorStr + simbolo, p.getX() + 5, p.getY() + 15, colorTexto);
        this.canvas.drawString(valorStr + simbolo, p.getX() + ancho - 20, p.getY() + alto - 5, colorTexto);
        this.canvas.drawString(simbolo, p.getX() + ancho / 2 - 5, p.getY() + alto / 2, colorTexto);
    }

    private String getSimbolo(Carta$Figura tipo) {
        switch (tipo) {
            case CORAZON -> {
                return "♥";
            }
            case DIAMANTE -> {
                return "♦";
            }
            case TREBOL -> {
                return "♣";
            }
            case ESPADA -> {
                return "♠";
            }
            default -> {
                return "?";
            }
        }
    }
}
