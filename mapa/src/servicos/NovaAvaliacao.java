package servicos;

import entidades.Aluno;
import entidades.Avaliacao;
import repositorios.AlunoRepositorio;
import repositorios.AvaliacaoRepositorio;
import servicos.validacoes.ValidadorEntrada;

import java.util.Locale;
import java.util.Scanner;

public class NovaAvaliacao {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void registrarAvaliacao() {
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setDescricao(ValidadorEntrada.validarNomeAvaliacao());
        avaliacao.atribuirNota(ValidadorEntrada.validarNota());
        System.out.print("Informe o registro do aluno: ");
        long registroAluno = scanner.nextLong();
        for (Aluno aluno : AlunoRepositorio.alunos) {
            if (aluno.getRegistro().equals(registroAluno)) {
                aluno.setAvaliacao(avaliacao);
                break;
            }
        }
        AvaliacaoRepositorio.avaliacoes.add(avaliacao);
        System.out.println("\n✅ AVALIAÇÃO CADASTRADA COM SUCESSO!");
    }

}
