import entidades.Aluno;
import entidades.Curso;
import entidades.Professor;

public class EduConnect {

    public static void main(String[] args) {
        Curso curso = new Curso("POO", 1L, 3.5);
        Aluno aluno = new Aluno("Jose", 123456L, curso);
        Professor professor = new Professor("Aroldo", "Engenheiro de Software", 1L);

        System.out.println(curso);
        System.out.println(aluno);
        System.out.println(professor);
    }

}
