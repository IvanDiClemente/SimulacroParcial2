import java.util.Objects;

public class Visita{

    private int fecha;
    private Motivo motivo;
    private String observacion;


    public int getFecha() {
        return fecha;
    }

    public Motivo getMotivo() {
        return motivo;
    }

    public String getObservacion() {
        return observacion;
    }


    public Visita(int fecha, Motivo motivo, String observacion, int numeroDeLegajo, int fechaUltimaActualizacion) {
        super(numeroDeLegajo, fechaUltimaActualizacion);
        this.fecha = fecha;
        this.motivo = motivo;
        this.observacion = observacion;
    }

    @Override
    public String toString() {
        return "Visita{ Fecha=" + fecha + ", Motivo=" + motivo + ", \nObservacion='" + observacion + " } ";
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Visita visita = (Visita) o;
        return fecha == visita.fecha && motivo == visita.motivo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha, motivo);
    }
}
