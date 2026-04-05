package exercicio2;

import java.util.Random;

public class Dado {

    private final int numeroDeFaces;
    private static final Random random = new Random();

    public Dado(int numeroDeFaces) {
        this.numeroDeFaces = numeroDeFaces;
    }

    public int rolar() {
        return random.nextInt(numeroDeFaces) + 1;
    }

    public int getNumeroDeFaces() {
        return numeroDeFaces;
    }
}
