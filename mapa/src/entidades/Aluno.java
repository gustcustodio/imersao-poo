package entidades;

public class Aluno {

    private String nome;
    private Long matricula;
    private Curso curso;
    private Avaliacao avaliacao;

    public Aluno() {
    }

    public Aluno(String nome, Long matricula, Curso curso, Avaliacao avaliacao) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.avaliacao = avaliacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getMatricula() {
        return matricula;
    }

    public void setMatricula(Long matricula) {
        this.matricula = matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Avaliacao getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Avaliacao avaliacao) {
        this.avaliacao = avaliacao;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", matricula=" + matricula +
                ", curso=" + curso +
                ", avaliacao=" + avaliacao +
                '}';
    }

}
