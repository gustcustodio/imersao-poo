import entidades.*;

public class EduConnect {

    public static void main(String[] args) {

        Curso curso = new Curso("POO", 1L, 3.5);
        Avaliacao avaliacao = new Avaliacao("P1");
        avaliacao.atribuirNota(5.5);
        Aluno aluno1 = new Aluno("Jose", 123456L, curso, avaliacao);
        /*
        Aluno aluno2 = new Aluno("Ana", 975468L, curso);
        Aluno aluno3 = new Aluno("Pedro", 254861L, curso);
        Aluno aluno4 = new Aluno("Antonio", 963578L, curso);
        Aluno aluno5 = new Aluno("Joao", 156487L, curso);
         */
        Professor professor = new Professor("Aroldo", "Engenheiro de Software", 1L);

        Turma turma = new Turma();
        turma.setCodigo(1L);
        turma.setCurso(curso);
        turma.setProfessor(professor);
        turma.adicionarAluno(aluno1);

        /*
        System.out.println(turma);
        System.out.println(aluno1);
         */

        CursoPresencial cursoPresencial = new CursoPresencial("Banco de dados", 2L, 15.0, 5);
        CursoEAD cursoEAD = new CursoEAD("Algoritmos", 3L, 12.0, "studeo.unicesumar.edu.br/disciplina/algoritmos");

        System.out.println(cursoPresencial.detalharCurso());
        System.out.println(cursoEAD.detalharCurso());

    }

}
