package entidades;

public class Avaliacao {

    private Double nota;
    private String descricao;

    public Avaliacao() {
    }

    public Avaliacao(String descricao) {
        this.descricao = descricao;
    }

    public Double getNota() {
        return nota;
    }

    public boolean atribuirNota(double nota) {
        if (nota < 0 || nota > 10) return false;
        this.nota = nota;
        return true;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Avaliacao{" +
                "nota=" + nota +
                ", descricao='" + descricao + '\'' +
                '}';
    }

}
