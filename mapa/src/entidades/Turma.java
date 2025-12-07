package entidades;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private Long codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma() {
    }

    public Turma(Long codigo, Professor professor, Curso curso, List<Aluno> alunos) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.alunos = alunos;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    /* todo verificar se essa é a melhor maneira de remover um aluno */
    public void removerAluno(int indice) {
        alunos.remove(indice);
    }

    @Override
    public String toString() {
        return "Turma{" +
                "codigo=" + codigo +
                ", professor=" + professor +
                ", curso=" + curso +
                ", alunos=" + alunos +
                '}';
    }

}
