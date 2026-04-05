package exercicio1;

public class Personagem {

    private final String nome;
    private final String raca;
    private String classe;
    private int nivel;
    private int pontosDeVida;
    private int pontosDeAtaque;
    private boolean estaVivo;

    public Personagem(String nome, String raca, String classe) {
        this.nome = nome;
        this.raca = raca;
        this.classe = classe;
        this.nivel = 1;
        this.pontosDeVida = 100;
        this.pontosDeAtaque = 10;
        this.estaVivo = true;
    }

    public int atacar() {
        if (!estaVivo) {
            System.out.println(nome + " não pode atacar — está morto.");
            return 0;
        }
        System.out.println(nome + " ataca causando " + pontosDeAtaque + " pontos de dano!");
        return pontosDeAtaque;
    }

    public void receberDano(int dano) {
        if (!estaVivo) return;
        pontosDeVida -= dano;
        System.out.println(nome + " recebeu " + dano + " de dano. PV restantes: " + pontosDeVida);
        if (pontosDeVida <= 0) {
            morrer();
        }
    }

    public void curar(int quantidade) {
        if (!estaVivo) {
            System.out.println(nome + " não pode ser curado — está morto.");
            return;
        }
        pontosDeVida += quantidade;
    }

    public void subirNivel() {
        nivel++;
        pontosDeAtaque += 5;
        pontosDeVida += 20;
        System.out.println(nome + " subiu para o nível " + nivel + "!");
    }

    private void morrer() {
        estaVivo = false;
        pontosDeVida = 0;
        System.out.println(nome + " morreu.");
    }

    @Override
    public String toString() {
        return "Personagem [Nome=" + nome + ", Raça=" + raca + ", Classe=" + classe
                + ", Nível=" + nivel + ", PV=" + pontosDeVida
                + ", Ataque=" + pontosDeAtaque + ", Vivo=" + estaVivo + "]";
    }

    public String getNome() { return nome; }
    public String getRaca() { return raca; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public int getPontosDeVida() { return pontosDeVida; }
    public void setPontosDeVida(int pontosDeVida) { this.pontosDeVida = pontosDeVida; }

    public int getPontosDeAtaque() { return pontosDeAtaque; }
    public void setPontosDeAtaque(int pontosDeAtaque) { this.pontosDeAtaque = pontosDeAtaque; }

    public boolean isEstaVivo() { return estaVivo; }
}
