package exercicio6;

import exercicio4.Data;

public class App {

    private String distribuidor;
    private String categoria;
    private Data dataUltimaAtualizacao;
    private String versao;
    private long tamanhoBytes;
    private String linguagem;
    private String descricao;

    public App(String distribuidor, String categoria, Data dataUltimaAtualizacao,
               String versao, long tamanhoBytes, String linguagem, String descricao) {
        this.distribuidor = distribuidor;
        this.categoria = categoria;
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
        this.versao = versao;
        this.tamanhoBytes = tamanhoBytes;
        this.linguagem = linguagem;
        if (descricao != null && descricao.length() > 500) {
            this.descricao = descricao.substring(0, 500);
        } else {
            this.descricao = descricao;
        }
    }

    @Override
    public String toString() {
        return "App [Distribuidor=" + distribuidor + ", Categoria=" + categoria
                + ", Versão=" + versao + ", Tamanho=" + tamanhoBytes + "B"
                + ", Idioma=" + linguagem + ", Última atualização=" + dataUltimaAtualizacao + "]";
    }

    public String getDistribuidor() { return distribuidor; }
    public void setDistribuidor(String distribuidor) { this.distribuidor = distribuidor; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Data getDataUltimaAtualizacao() { return dataUltimaAtualizacao; }
    public void setDataUltimaAtualizacao(Data dataUltimaAtualizacao) {
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
    }

    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }

    public long getTamanhoBytes() { return tamanhoBytes; }
    public void setTamanhoBytes(long tamanhoBytes) { this.tamanhoBytes = tamanhoBytes; }

    public String getLinguagem() { return linguagem; }
    public void setLinguagem(String linguagem) { this.linguagem = linguagem; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) {
        if (descricao != null && descricao.length() > 500) {
            this.descricao = descricao.substring(0, 500);
        } else {
            this.descricao = descricao;
        }
    }
}
