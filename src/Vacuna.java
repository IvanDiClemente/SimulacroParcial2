public class Vacuna extends ClaseGenerica{

    private String tipo;
    private int fecha;

    public String getTipo() {
        return tipo;
    }

    public int getFecha() {
        return fecha;
    }

    public Vacuna(String tipo, int fecha, int numeroDeLegajo, int fechaUltimaActualizacion) {
        super(numeroDeLegajo, fechaUltimaActualizacion);
        this.tipo = tipo;
        this.fecha = fecha;
    }
}
