package entidades;

public class Administrador extends Usuario implements Autenticacao {

    private String nome;
    private Long registro;
    private Long senha;

    public Administrador() {
    }

    public Administrador(String nome, Long registro, Long senha) {
        this.nome = nome;
        this.registro = registro;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
        return "Administrador{" +
                "nome='" + nome + '\'' +
                ", registro=" + registro +
                '}';
    }

    @Override
    public boolean autenticar(Long login, Long senha) {
        if (login.equals(getRegistro()) && senha.equals(getSenha())) return true;
        return false;
    }

}
