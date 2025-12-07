package servicos.validacoes;

import repositorios.AlunoRepositorio;
import repositorios.CursoRepositorio;
import repositorios.ProfessorRepositorio;

import java.util.Scanner;

public class ValidadorEntrada {

    private static final Scanner scanner = new Scanner(System.in);

    public static String validarNome(String mensagem) {
        String nome;
        while (true) {
            System.out.print(mensagem);
            nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("❌ O nome não pode estar vazio.");
                continue;
            }
            if (nome.length() < 3) {
                System.out.println("❌ O nome deve ter pelo menos 3 caracteres.");
                continue;
            }
            if (!nome.matches("^[A-Za-zÀ-ÿ ]+$")) {
                System.out.println("❌ O nome deve conter apenas letras e espaços.");
                continue;
            }
            return nome;
        }
    }

    public static String validarEspecialidade() {
        String esp;
        while (true) {
            System.out.print("Informe a especialidade do professor: ");
            esp = scanner.nextLine().trim();

            if (esp.isEmpty()) {
                System.out.println("❌ A especialidade não pode estar vazia.");
                continue;
            }
            if (!esp.matches("^[A-Za-zÀ-ÿ ]+$")) {
                System.out.println("❌ A especialidade deve conter apenas letras e espaços.");
                continue;
            }
            return esp;
        }
    }

    public static long validarRegistroAluno() {
        while (true) {
            System.out.print("Informe o número de registro do aluno: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ O registro não pode estar vazio.");
                continue;
            }
            if (!input.matches("\\d+")) {
                System.out.println("❌ O registro deve conter apenas números.");
                continue;
            }

            long registro = Long.parseLong(input);

            if (registro <= 0) {
                System.out.println("❌ O registro deve ser positivo.");
                continue;
            }

            boolean existe = AlunoRepositorio.alunos.stream()
                    .anyMatch(a -> a.getRegistro() == registro);

            if (existe) {
                System.out.println("❌ Já existe um aluno com esse número de registro.");
                continue;
            }

            return registro;
        }
    }

    public static long validarRegistroProfessor() {
        while (true) {
            System.out.print("Informe o número de registro do professor: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ O registro não pode estar vazio.");
                continue;
            }
            if (!input.matches("\\d+")) {
                System.out.println("❌ O registro deve conter apenas números.");
                continue;
            }

            long registro = Long.parseLong(input);

            if (registro <= 0) {
                System.out.println("❌ O registro deve ser positivo.");
                continue;
            }

            boolean existe = ProfessorRepositorio.professores.stream()
                    .anyMatch(p -> p.getRegistro() == registro);

            if (existe) {
                System.out.println("❌ Já existe um professor com esse número de registro.");
                continue;
            }

            return registro;
        }
    }

    public static long validarSenha() {
        while (true) {
            System.out.print("Informe a senha (mínimo 4 dígitos): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ A senha não pode estar vazia.");
                continue;
            }
            if (!input.matches("\\d+")) {
                System.out.println("❌ A senha deve conter apenas números.");
                continue;
            }
            if (input.length() < 4) {
                System.out.println("❌ A senha deve ter pelo menos 4 dígitos.");
                continue;
            }

            return Long.parseLong(input);
        }
    }

    public static String validarNomeCurso() {
        String nome;
        while (true) {
            System.out.print("\nInforme o nome do curso: ");
            nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("❌ O nome não pode estar vazio.");
                continue;
            }
            if (nome.length() < 3) {
                System.out.println("❌ O nome deve ter pelo menos 3 caracteres.");
                continue;
            }
            return nome;
        }
    }

    public static long validarCodigoCurso() {
        while (true) {
            System.out.print("Informe o código do curso: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ O código não pode estar vazio.");
                continue;
            }
            if (!input.matches("\\d+")) {
                System.out.println("❌ O código deve conter apenas números.");
                continue;
            }

            long codigo = Long.parseLong(input);

            boolean existe = CursoRepositorio.cursos.stream()
                    .anyMatch(c -> c.getCodigo() == codigo);

            if (existe) {
                System.out.println("❌ Já existe um curso com esse código.");
                continue;
            }

            return codigo;
        }
    }

    public static double validarCargaHoraria() {
        while (true) {
            System.out.print("Informe a carga horária do curso: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ A carga horária não pode estar vazia.");
                continue;
            }
            if (!input.matches("\\d+(\\.\\d+)?")) {
                System.out.println("❌ A carga horária deve ser um número válido.");
                continue;
            }

            double carga = Double.parseDouble(input);

            if (carga <= 0) {
                System.out.println("❌ A carga horária deve ser maior que 0.");
                continue;
            }

            return carga;
        }
    }

    public static String validarNomeAvaliacao() {
        while (true) {
            System.out.print("\nInforme o nome da avaliação: ");
            String nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("❌ O nome da avaliação não pode estar vazio.");
                continue;
            }
            if (nome.length() < 3) {
                System.out.println("❌ O nome da avaliação deve ter pelo menos 3 caracteres.");
                continue;
            }

            return nome;
        }
    }

    public static double validarNota() {
        while (true) {
            System.out.print("Informe a nota da avaliação (0 a 10): ");
            String input = scanner.nextLine().trim();

            if (!input.matches("\\d+(\\.\\d+)?")) {
                System.out.println("❌ A nota deve ser um número válido.");
                continue;
            }

            double nota = Double.parseDouble(input);

            if (nota < 0 || nota > 10) {
                System.out.println("❌ A nota deve estar entre 0 e 10.");
                continue;
            }

            return nota;
        }
    }

}

