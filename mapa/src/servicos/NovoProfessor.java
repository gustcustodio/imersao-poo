package servicos;

import entidades.Professor;
import repositorios.ProfessorRepositorio;
import servicos.validacoes.ValidadorEntrada;

public class NovoProfessor {

    public static void registrarProfessor() {
        Professor professor = new Professor();
        professor.setNome(ValidadorEntrada.validarNome("\nInforme o nome do professor: "));
        professor.setEspecialidade(ValidadorEntrada.validarEspecialidade());
        professor.setRegistro(ValidadorEntrada.validarRegistroProfessor());
        professor.setSenha(ValidadorEntrada.validarSenha());
        ProfessorRepositorio.professores.add(professor);
        System.out.println("\n✅ PROFESSOR CADASTRADO COM SUCESSO!");
    }

}
