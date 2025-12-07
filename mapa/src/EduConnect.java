import entidades.Aluno;
import entidades.Curso;
import entidades.Professor;
import entidades.Turma;

public class EduConnect {

    public static void main(String[] args) {

        Curso curso = new Curso("POO", 1L, 3.5);
        Aluno aluno1 = new Aluno("Jose", 123456L, curso);
        Aluno aluno2 = new Aluno("Ana", 975468L, curso);
        Aluno aluno3 = new Aluno("Pedro", 254861L, curso);
        Aluno aluno4 = new Aluno("Antonio", 963578L, curso);
        Aluno aluno5 = new Aluno("Joao", 156487L, curso);
        Professor professor = new Professor("Aroldo", "Engenheiro de Software", 1L);

        Turma turma = new Turma();
        turma.setCodigo(1L);
        turma.setCurso(curso);
        turma.setProfessor(professor);
        turma.adicionarAluno(aluno1);
        turma.removerAluno(0);
        System.out.println(turma);

    }

}
