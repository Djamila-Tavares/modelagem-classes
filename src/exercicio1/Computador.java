package exercicio1;

public class Computador {

    private final String marca;
    private final String processador;
    private final int ramGB;
    private int armazenamentoGB;
    private String sistemaOperativo;
    private boolean estaLigado;
    private int usoCPUPercent;

    public Computador(String marca, String processador, int ramGB,
                      int armazenamentoGB, String sistemaOperativo) {
        this.marca = marca;
        this.processador = processador;
        this.ramGB = ramGB;
        this.armazenamentoGB = armazenamentoGB;
        this.sistemaOperativo = sistemaOperativo;
        this.estaLigado = false;
        this.usoCPUPercent = 0;
    }

    public void ligar() {
        estaLigado = true;
        usoCPUPercent = 5;
    }

    public void desligar() {
        estaLigado = false;
        usoCPUPercent = 0;
    }

    public void instalarPrograma(String nomePrograma) {
        if (!estaLigado) {
            System.out.println("Ligue o computador primeiro.");
            return;
        }
        System.out.println("A instalar: " + nomePrograma);
    }

    public void atualizarSistema() {
        if (!estaLigado) {
            System.out.println("Ligue o computador primeiro.");
            return;
        }
        System.out.println("A atualizar " + sistemaOperativo);
    }

    public String verificarEspecificacoes() {
        return "CPU: " + processador + " | RAM: " + ramGB + "GB | Disco: " + armazenamentoGB + "GB";
    }

    @Override
    public String toString() {
        return "Computador [Marca=" + marca + ", " + verificarEspecificacoes()
                + ", SO=" + sistemaOperativo + ", Ligado=" + estaLigado + "]";
    }

    public String getMarca() { return marca; }
    public String getProcessador() { return processador; }
    public int getRamGB() { return ramGB; }
    public int getArmazenamentoGB() { return armazenamentoGB; }
    public void setArmazenamentoGB(int armazenamentoGB) { this.armazenamentoGB = armazenamentoGB; }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { this.sistemaOperativo = sistemaOperativo; }

    public boolean isEstaLigado() { return estaLigado; }

    public int getUsoCPUPercent() { return usoCPUPercent; }
    public void setUsoCPUPercent(int usoCPUPercent) { this.usoCPUPercent = usoCPUPercent; }
}
