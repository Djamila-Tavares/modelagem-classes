package exercicio1;

public class LanternaEletrica {

    private final String marca;
    private final String tipoPilha;
    private final int numeroPilhas;
    private double potenciaWatts;
    private int nivelBateria;
    private boolean estaLigada;
    private String modoDeLuz;

    public LanternaEletrica(String marca, String tipoPilha, int numeroPilhas, double potenciaWatts) {
        this.marca = marca;
        this.tipoPilha = tipoPilha;
        this.numeroPilhas = numeroPilhas;
        this.potenciaWatts = potenciaWatts;
        this.nivelBateria = 100;
        this.estaLigada = false;
        this.modoDeLuz = "Normal";
    }

    public void ligar() {
        if (nivelBateria == 0) {
            System.out.println("Bateria esgotada. Troque as pilhas.");
            return;
        }
        estaLigada = true;
    }

    public void desligar() {
        estaLigada = false;
    }

    public void trocarPilhas() {
        nivelBateria = 100;
    }

    public void alterarModo(String modo) {
        this.modoDeLuz = modo;
    }

    public String verificarBateria() {
        String estado;
        if (nivelBateria > 60) estado = "Boa";
        else if (nivelBateria > 20) estado = "Fraca";
        else estado = "Crítica";
        return "Bateria: " + nivelBateria + "% (" + estado + ")";
    }

    @Override
    public String toString() {
        return "Lanterna [Marca=" + marca + ", Pilha=" + tipoPilha + "x" + numeroPilhas
                + ", Potência=" + potenciaWatts + "W, " + verificarBateria()
                + ", Modo=" + modoDeLuz + ", Ligada=" + estaLigada + "]";
    }

    public String getMarca() { return marca; }
    public String getTipoPilha() { return tipoPilha; }
    public int getNumeroPilhas() { return numeroPilhas; }

    public double getPotenciaWatts() { return potenciaWatts; }
    public void setPotenciaWatts(double potenciaWatts) { this.potenciaWatts = potenciaWatts; }

    public int getNivelBateria() { return nivelBateria; }
    public void setNivelBateria(int nivelBateria) { this.nivelBateria = nivelBateria; }

    public boolean isEstaLigada() { return estaLigada; }

    public String getModoDeLuz() { return modoDeLuz; }
    public void setModoDeLuz(String modoDeLuz) { this.modoDeLuz = modoDeLuz; }
}
