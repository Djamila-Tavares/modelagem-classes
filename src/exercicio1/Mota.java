package exercicio1;

public class Mota {

    private final String marca;
    private final String modelo;
    private final int ano;
    private final int cilindrada;
    private String cor;
    private int velocidadeAtual;
    private boolean estaLigada;
    private double nivelCombustivel;

    public Mota(String marca, String modelo, int ano, int cilindrada, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cilindrada = cilindrada;
        this.cor = cor;
        this.velocidadeAtual = 0;
        this.estaLigada = false;
        this.nivelCombustivel = 15.0;
    }

    public void ligar() {
        if (nivelCombustivel == 0) {
            System.out.println("Sem combustível. Abasteça a mota.");
            return;
        }
        estaLigada = true;
    }

    public void desligar() {
        estaLigada = false;
        velocidadeAtual = 0;
    }

    public void acelerar(int incremento) {
        if (!estaLigada) {
            System.out.println("A mota está desligada.");
            return;
        }
        velocidadeAtual += incremento;
        nivelCombustivel = Math.max(0, nivelCombustivel - 0.1);
    }

    public void travar(int decremento) {
        velocidadeAtual = Math.max(0, velocidadeAtual - decremento);
    }

    public void abastecer(double litros) {
        nivelCombustivel += litros;
        System.out.println("Abastecida com " + litros + "L. Total: " + nivelCombustivel + "L");
    }

    @Override
    public String toString() {
        return "Mota [Marca=" + marca + ", Modelo=" + modelo + ", Ano=" + ano
                + ", Cilindrada=" + cilindrada + "cc, Cor=" + cor
                + ", Velocidade=" + velocidadeAtual + "km/h, Ligada=" + estaLigada + "]";
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public int getCilindrada() { return cilindrada; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public int getVelocidadeAtual() { return velocidadeAtual; }
    public void setVelocidadeAtual(int velocidadeAtual) { this.velocidadeAtual = velocidadeAtual; }

    public boolean isEstaLigada() { return estaLigada; }

    public double getNivelCombustivel() { return nivelCombustivel; }
    public void setNivelCombustivel(double nivelCombustivel) { this.nivelCombustivel = nivelCombustivel; }
}
