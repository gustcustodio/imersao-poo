package servicos;

import entidades.Aluno;
import entidades.Curso;
import entidades.Professor;
import entidades.Turma;
import repositorios.AlunoRepositorio;
import repositorios.CursoRepositorio;
import repositorios.ProfessorRepositorio;
import repositorios.TurmaRepositorio;

public class Relatorios {

    public static void mostrarRelatorios() {
        System.out.println("\nAlunos cadastrados: ");
        for (Aluno aluno : AlunoRepositorio.alunos) {
            System.out.println(aluno.gerarRelatorio());
        }
        System.out.println("\nProfessores cadastrados: ");
        for (Professor professor : ProfessorRepositorio.professores) {
            System.out.println(professor.gerarRelatorio());
        }
        System.out.println("\nCursos cadastrados: ");
        for (Curso curso : CursoRepositorio.cursos) {
            System.out.println(curso);
        }
        System.out.println("\nTurmas cadastradas: ");
        for (Turma turma : TurmaRepositorio.turmas) {
            System.out.println(turma);
        }
    }

}
