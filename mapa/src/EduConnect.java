import entidades.*;

public class EduConnect {

    public static void main(String[] args) {

        Curso curso = new Curso("POO", 1L, 3.5);
        Avaliacao avaliacao = new Avaliacao("P1");
        avaliacao.atribuirNota(5.5);
        Aluno aluno1 = new Aluno("Jose", 123456L, 59745L, curso, avaliacao);
        Professor professor = new Professor("Aroldo", "Engenheiro de Software", 1L, 7485L);

        Turma turma = new Turma();
        turma.setCodigo(1L);
        turma.setCurso(curso);
        turma.setProfessor(professor);
        turma.adicionarAluno(aluno1);

        System.out.println(aluno1.autenticar(123456L, 59745L));
        System.out.println(professor.autenticar(1L, 7485L));

        Usuario alunoClasseAbstrata = new Aluno();
        Usuario professorClasseAbstrata = new Professor();
        Usuario administradorClasseAbstrata = new Administrador();

        System.out.println(aluno1.gerarRelatorio());
        System.out.println(professor.gerarRelatorio());

    }

}
