public class Juego {
    public static void main(String[] args) {
        Mazo mazo = new Mazo();
        System.out.println("=== Mazo inicial ===");
        System.out.println("Cartas en mazo: " + mazo.cartasRestantes());

        mazo.barajar();
        System.out.println("\n=== Mazo barajado ===");
        System.out.println("Cartas en mazo: " + mazo.cartasRestantes());
        Jugador j1 = new Jugador("Mia");
        Jugador j2 = new Jugador("Wil");
        var manos = mazo.repartir(2, 5);
        j1.asignarCartas(manos.get(0));
        j2.asignarCartas(manos.get(1));

        System.out.println("\n=== Después de repartir ===");
        System.out.println(j1);
        System.out.println(j2);
        System.out.println("Cartas restantes en mazo: " + mazo.cartasRestantes());
        Carta cartaQuitada = j2.quitarCarta(0);
        System.out.println("\nLuis se deshizo de: " + cartaQuitada);
        System.out.println(j2);
        mazo.agregarCarta(cartaQuitada);
        System.out.println("\n=== Después de regresar carta al mazo ===");
        System.out.println("Cartas restantes en mazo: " + mazo.cartasRestantes());
        mazo.restablecerMazo();
        System.out.println("\n=== Mazo restablecido ===");
        System.out.println("Cartas en mazo: " + mazo.cartasRestantes());
    }
}
