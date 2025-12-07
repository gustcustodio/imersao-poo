package entidades;

public class Professor extends Usuario implements Autenticacao {

    private String nome;
    private String especialidade;
    private Long registro;
    private Long senha;

    public Professor() {
    }

    public Professor(String nome, String especialidade, Long registro, Long senha) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.registro = registro;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Long getRegistro() {
        return registro;
    }

    public void setRegistro(Long registro) {
        this.registro = registro;
    }

    private Long getSenha() {
        return senha;
    }

    public void setSenha(Long senha) {
        this.senha = senha;
    }

    @Override
    public String gerarRelatorio() {
        return "Professor{" +
                "nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", registro=" + registro +
                '}';
    }

    @Override
    public boolean autenticar(Long login, Long senha) {
        if (login.equals(getRegistro()) && senha.equals(getSenha())) return true;
        return false;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", registro=" + registro +
                '}';
    }

}
