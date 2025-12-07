package entidades;

public class CursoPresencial extends Curso {

    private Integer salaDeAula;

    public CursoPresencial(String nome, Long codigo, Double cargaHoraria, Integer salaDeAula) {
        super(nome, codigo, cargaHoraria);
        this.salaDeAula = salaDeAula;
    }

    public Integer getSalaDeAula() {
        return salaDeAula;
    }

    public void setSalaDeAula(Integer salaDeAula) {
        this.salaDeAula = salaDeAula;
    }

    public String detalharCurso() {
        return "CursoPresencial{" +
                "nome='" + super.getNome() + '\'' +
                ", codigo=" + super.getCodigo() +
                ", cargaHoraria=" + super.getCargaHoraria() +
                ", salaDeAula=" + salaDeAula +
                '}';
    }

}
