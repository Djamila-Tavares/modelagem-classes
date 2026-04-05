package exercicio4;

public class Data {

    private int dia;
    private int mes;
    private int ano;

    private static final String[] NOMES_MESES = {
        "", "janeiro", "fevereiro", "março", "abril", "maio", "junho",
        "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
    };

    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public void imprimirData() {
        System.out.printf("%02d/%02d/%04d%n", dia, mes, ano);
    }

    public void imprimirDataPorExtenso() {
        System.out.println(dia + " de " + nomeMes() + " de " + ano);
    }

    public void imprimirDataPorExtenso(String cidade) {
        System.out.println(cidade + ", " + dia + " de " + nomeMes() + " de " + ano);
    }

    private String nomeMes() {
        if (mes < 1 || mes > 12) return "mês inválido";
        return NOMES_MESES[mes];
    }

    public int getDia() { return dia; }
    public void setDia(int dia) { this.dia = dia; }

    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
