package servicos;

import entidades.Aluno;
import entidades.Curso;
import repositorios.CursoRepositorio;
import servicos.validacoes.ValidadorEntrada;

import java.util.Locale;
import java.util.Scanner;

public class NovoCurso {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void registrarCurso() {
        Curso curso = new Curso();
        curso.setNome(ValidadorEntrada.validarNomeCurso());
        curso.setCodigo(ValidadorEntrada.validarCodigoCurso());
        curso.setCargaHoraria(ValidadorEntrada.validarCargaHoraria());
        CursoRepositorio.cursos.add(curso);
        System.out.println("\n✅ CURSO CADASTRADO COM SUCESSO!");
    }

}
