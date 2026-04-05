package exercicio7;

import exercicio4.Data;
import java.util.HashMap;
import java.util.Map;

public class ContaBancaria {

    private String iban;
    private String titularId;
    private String titularNome;
    private double saldo;
    private double limite;
    private Data dataAbertura;
    private double limiteDescoberto;
    private String moeda;

    // Simula um registo de contas para suportar transferências
    private static final Map<String, ContaBancaria> contasRegistadas = new HashMap<>();

    public ContaBancaria(String iban, String titularId, String titularNome,
                         double saldo, double limite, Data dataAbertura,
                         double limiteDescoberto, String moeda) {
        this.iban = iban;
        this.titularId = titularId;
        this.titularNome = titularNome;
        this.saldo = saldo;
        this.limite = limite;
        this.dataAbertura = dataAbertura;
        this.limiteDescoberto = limiteDescoberto;
        this.moeda = moeda;
        contasRegistadas.put(iban, this);
    }

    // Regista uma conta para ser encontrada em transferências
    public static void registarConta(ContaBancaria conta) {
        contasRegistadas.put(conta.iban, conta);
    }

    // Devolve o IBAN da conta
    public String obterIBAN() {
        return iban;
    }

    // Devolve o nome do titular
    public String obterNomeTitular() {
        return titularNome;
    }

    // Consulta o saldo atual
    public double consultarSaldo() {
        return saldo;
    }

    // Consulta o limite livre (saldo + limite a descoberto - saldo negativo já utilizado)
    public double consultarLimiteLivre() {
        return saldo + limiteDescoberto;
    }

    // Deposita um montante. Retorna true se bem sucedido.
    public boolean depositar(double montante) {
        if (montante <= 0) {
            System.out.println("Montante inválido para depósito.");
            return false;
        }
        saldo += montante;
        System.out.printf("Depósito de %.2f %s efetuado. Saldo: %.2f %s%n",
                montante, moeda, saldo, moeda);
        return true;
    }

    // Levanta um montante. Retorna true se bem sucedido.
    public boolean levantar(double montante) {
        if (montante <= 0) {
            System.out.println("Montante inválido para levantamento.");
            return false;
        }
        if (montante > consultarLimiteLivre()) {
            System.out.println("Saldo insuficiente. Limite livre: " + consultarLimiteLivre() + " " + moeda);
            return false;
        }
        saldo -= montante;
        System.out.printf("Levantamento de %.2f %s efetuado. Saldo: %.2f %s%n",
                montante, moeda, saldo, moeda);
        return true;
    }

    // Transfere para outra conta pelo IBAN. Retorna true se bem sucedido.
    public boolean transferirPara(String destinoIBAN, double montante) {
        if (!levantar(montante)) {
            return false;
        }
        ContaBancaria destino = contasRegistadas.get(destinoIBAN);
        if (destino == null) {
            // Desfaz o levantamento se a conta destino não existir
            saldo += montante;
            System.out.println("Conta destino não encontrada. Transferência cancelada.");
            return false;
        }
        destino.depositar(montante);
        System.out.printf("Transferência de %.2f %s para %s (%s) efetuada com sucesso.%n",
                montante, moeda, destinoIBAN, destino.obterNomeTitular());
        return true;
    }

    @Override
    public String toString() {
        return "ContaBancaria [IBAN=" + iban + ", Titular=" + titularNome
                + ", Saldo=" + saldo + " " + moeda
                + ", LimiteDescoberto=" + limiteDescoberto + " " + moeda
                + ", Abertura=" + dataAbertura + "]";
    }

    // Getters e Setters
    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }

    public String getTitularId() { return titularId; }
    public void setTitularId(String titularId) { this.titularId = titularId; }

    public String getTitularNome() { return titularNome; }
    public void setTitularNome(String titularNome) { this.titularNome = titularNome; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public double getLimite() { return limite; }
    public void setLimite(double limite) { this.limite = limite; }

    public Data getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(Data dataAbertura) { this.dataAbertura = dataAbertura; }

    public double getLimiteDescoberto() { return limiteDescoberto; }
    public void setLimiteDescoberto(double limiteDescoberto) { this.limiteDescoberto = limiteDescoberto; }

    public String getMoeda() { return moeda; }
    public void setMoeda(String moeda) { this.moeda = moeda; }
}
