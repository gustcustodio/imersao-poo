import servicos.*;

import java.util.Locale;
import java.util.Scanner;

public class EduConnect {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        int opcao = -1;

        do {
            System.out.println("\n[1] Cadastrar um novo aluno");
            System.out.println("[2] Cadastrar um novo professor");
            System.out.println("[3] Cadastrar um novo curso");
            System.out.println("[4] Criar uma nova turma");
            System.out.println("[5] Registrar avaliações");
            System.out.println("[6] Gerar relatórios gerais");
            System.out.println("[7] Sair\n");
            System.out.print("Digite o número da opção desejada: ");

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("\n⚠️ Entrada vazia. Digite um número entre 1 e 7.");
                continue;
            }

            try {
                opcao = Integer.parseInt(input);

                if (opcao <= 0 || opcao > 7) {
                    System.out.println("\n⚠️ Opção inválida. Digite um número entre 1 e 6.");
                } else {
                    formulario(opcao);
                }

            } catch (NumberFormatException e) {
                System.out.println("\n⚠️ Entrada inválida. Digite apenas números.");
            }

        } while (opcao != 7);

    }

    private static void formulario(int opcao) {
        switch (opcao) {
            case 1:
                NovoAluno.registrarAluno();
                dashedLines();
                break;
            case 2:
                NovoProfessor.registrarProfessor();
                dashedLines();
                break;
            case 3:
                NovoCurso.registrarCurso();
                dashedLines();
                break;
            case 4:
                NovaTurma.registrarTurma();
                dashedLines();
                break;
            case 5:
                NovaAvaliacao.registrarAvaliacao();
                dashedLines();
                break;
            case 6:
                Relatorios.mostrarRelatorios();
                dashedLines();
                break;
            case 7:
                System.out.println("\n\uD83D\uDC4B Saindo do sistema. Até logo!");
        }
    }

    private static void dashedLines() {
        char trace = '-';
        int repetition = 100;

        System.out.println();

        for (int i = 0; i < repetition; i++) {
            System.out.print(trace);
        }

        System.out.println();
    }

}
