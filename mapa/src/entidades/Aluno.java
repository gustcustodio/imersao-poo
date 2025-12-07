package entidades;

import repositorios.CursoRepositorio;

public class Aluno extends Usuario implements Autenticacao {

    private String nome;
    private Long registro;
    private Long senha;
    private Curso curso;
    private Avaliacao avaliacao;

    public Aluno() {
    }

    public Aluno(String nome, Long registro, Long senha, Curso curso, Avaliacao avaliacao) {
        this.nome = nome;
        this.registro = registro;
        this.senha = senha;
        this.curso = curso;
        this.avaliacao = avaliacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getRegistro() {
        return registro;
    }

    public void setRegistro(Long registro) {
        this.registro = registro;
    }

    private Long getSenha() {
        return senha;
    }

    public void setSenha(Long senha) {
        this.senha = senha;
    }

    @Override
    public String gerarRelatorio() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", registro=" + registro +
                ", curso=" + curso +
                ", avaliacao=" + avaliacao +
                '}';
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(long codigoDoCurso) {
        for (Curso curso : CursoRepositorio.cursos) {
            if (curso.getCodigo().equals(codigoDoCurso)) {
                this.curso = curso;
            }
        }
    }

    public Avaliacao getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Avaliacao avaliacao) {
        this.avaliacao = avaliacao;
    }

    @Override
    public boolean autenticar(Long login, Long senha) {
        if (login.equals(getRegistro()) && senha.equals(getSenha())) return true;
        return false;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", registro=" + registro +
                ", curso=" + curso +
                ", avaliacao=" + avaliacao +
                '}';
    }

}
