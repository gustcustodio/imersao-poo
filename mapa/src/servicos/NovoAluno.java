package servicos;

import entidades.Aluno;
import repositorios.AlunoRepositorio;
import servicos.validacoes.ValidadorEntrada;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class NovoAluno {

    public static void registrarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome(ValidadorEntrada.validarNome("\nInforme o nome do aluno: "));
        aluno.setRegistro(ValidadorEntrada.validarRegistroAluno());
        aluno.setSenha(ValidadorEntrada.validarSenha());
        AlunoRepositorio.alunos.add(aluno);
        System.out.println("\n✅ ALUNO CADASTRADO COM SUCESSO!");
    }

}
