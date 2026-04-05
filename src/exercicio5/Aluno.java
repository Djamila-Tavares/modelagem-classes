package exercicio5;

import exercicio4.Data;

public class Aluno {

    private String nome;
    private String apelido;
    private Data dataNascimento;
    private String numeroMatricula;
    private String nomeUsuario;
    private String senha;

    public Aluno(String nome, String apelido, Data dataNascimento,
                 String numeroMatricula, String nomeUsuario, String senha) {
        this.nome = nome;
        this.apelido = apelido;
        this.dataNascimento = dataNascimento;
        this.numeroMatricula = numeroMatricula;
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
    }

    @Override
    public String toString() {
        return "Aluno [Nome=" + nome + " " + apelido
                + ", Matrícula=" + numeroMatricula
                + ", Nascimento=" + dataNascimento
                + ", Usuário=" + nomeUsuario + "]";
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public Data getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Data dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) { this.numeroMatricula = numeroMatricula; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}
