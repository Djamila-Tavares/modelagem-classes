package exercicio2;

public class ProgramaDado {

    public static void main(String[] args) {
        Dado dado6  = new Dado(6);
        Dado dado8  = new Dado(8);
        Dado dado12 = new Dado(12);

        Dado[] dados = { dado6, dado8, dado12 };

        for (Dado dado : dados) {
            System.out.println("--- Dado de " + dado.getNumeroDeFaces() + " faces ---");
            for (int jogada = 1; jogada <= 3; jogada++) {
                int resultado = dado.rolar();
                System.out.println("  Jogada " + jogada + ": " + resultado);
            }
        }
    }
}
