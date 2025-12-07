package entidades;

public class CursoEAD extends Curso {

    private String plataformaVirtual;

    public CursoEAD(String nome, Long codigo, Double cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        this.plataformaVirtual = plataformaVirtual;
    }

    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }

    public void setPlataformaVirtual(String plataformaVirtual) {
        this.plataformaVirtual = plataformaVirtual;
    }

    public String detalharCurso() {
        return "CursoEAD{" +
                "nome='" + super.getNome() + '\'' +
                ", codigo=" + super.getCodigo() +
                ", cargaHoraria=" + super.getCargaHoraria() +
                ", plataformaVirtual='" + plataformaVirtual + '\'' +
                '}';
    }

}
