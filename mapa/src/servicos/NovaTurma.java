package servicos;

import entidades.Aluno;
import entidades.Curso;
import entidades.Professor;
import entidades.Turma;
import repositorios.AlunoRepositorio;
import repositorios.CursoRepositorio;
import repositorios.ProfessorRepositorio;
import repositorios.TurmaRepositorio;

import java.util.Locale;
import java.util.Scanner;

public class NovaTurma {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void registrarTurma() {
        Turma turma = new Turma();
        System.out.print("\nInforme o código da turma: ");
        turma.setCodigo(scanner.nextLong());

        System.out.print("Informe o número de registro do professor da turma: ");
        long registroDoProfessor = scanner.nextLong();
        for (Professor professor : ProfessorRepositorio.professores) {
            if (professor.getRegistro().equals(registroDoProfessor)) {
                turma.setProfessor(professor);
            } else {
                turma.setProfessor(null);
            }
        }

        System.out.print("Informe o código do curso da turma: ");
        long codigoDoCurso = scanner.nextLong();
        for (Curso curso : CursoRepositorio.cursos) {
            if (curso.getCodigo().equals(codigoDoCurso)) {
                turma.setCurso(curso);
            } else {
                turma.setCurso(null);
            }
        }

        int opcao = -1;

        do {
            System.out.print("Informe o número de registro do aluno da turma: ");
            long registroDoAluno = scanner.nextLong();
            for (Aluno aluno : AlunoRepositorio.alunos) {
                if (aluno.getRegistro().equals(registroDoAluno)) {
                    turma.getAlunos().add(aluno);
                    aluno.setCurso(turma.getCurso().getCodigo());
                }
            }
            System.out.println("\nDeseja registar mais um aluno? ");
            System.out.println("[1] SIM");
            System.out.println("[2] NÃO");
            System.out.print("\nDigite o número da opção desejada: ");
            opcao = scanner.nextInt();
        } while (opcao != 2);

        System.out.println("\n✅ TURMA CADASTRADA COM SUCESSO!");
        TurmaRepositorio.turmas.add(turma);
    }

}
