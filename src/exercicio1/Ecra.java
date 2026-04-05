package exercicio1;

public class Ecra {

    private final String marca;
    private final double tamanhoPolegadas;
    private final String tipoPainel;
    private int resolucaoLargura;
    private int resolucaoAltura;
    private int brilho;
    private boolean estaLigada;

    public Ecra(String marca, double tamanhoPolegadas, String tipoPainel,
                int resolucaoLargura, int resolucaoAltura) {
        this.marca = marca;
        this.tamanhoPolegadas = tamanhoPolegadas;
        this.tipoPainel = tipoPainel;
        this.resolucaoLargura = resolucaoLargura;
        this.resolucaoAltura = resolucaoAltura;
        this.brilho = 50;
        this.estaLigada = false;
    }

    public void ligar() {
        estaLigada = true;
        System.out.println("Ecrã " + marca + " ligado.");
    }

    public void desligar() {
        estaLigada = false;
        System.out.println("Ecrã " + marca + " desligado.");
    }

    public void ajustarBrilho(int novoBrilho) {
        if (novoBrilho < 0 || novoBrilho > 100) {
            System.out.println("Brilho inválido. Use um valor entre 0 e 100.");
            return;
        }
        this.brilho = novoBrilho;
    }

    public String mostrarResolucao() {
        return resolucaoLargura + "x" + resolucaoAltura + " px";
    }

    public String obterEstado() {
        return estaLigada ? "Ligada" : "Desligada";
    }

    @Override
    public String toString() {
        return "Ecrã [Marca=" + marca + ", Tamanho=" + tamanhoPolegadas + "\", Painel=" + tipoPainel
                + ", Resolução=" + mostrarResolucao() + ", Brilho=" + brilho + "%, Estado=" + obterEstado() + "]";
    }

    public String getMarca() { return marca; }
    public double getTamanhoPolegadas() { return tamanhoPolegadas; }
    public String getTipoPainel() { return tipoPainel; }

    public int getResolucaoLargura() { return resolucaoLargura; }
    public void setResolucaoLargura(int resolucaoLargura) { this.resolucaoLargura = resolucaoLargura; }

    public int getResolucaoAltura() { return resolucaoAltura; }
    public void setResolucaoAltura(int resolucaoAltura) { this.resolucaoAltura = resolucaoAltura; }

    public int getBrilho() { return brilho; }
    public void setBrilho(int brilho) { ajustarBrilho(brilho); }

    public boolean isEstaLigada() { return estaLigada; }
}
