public class ClaseGenerica <T>{

    private int numeroDeLegajo;
    private int fechaUltimaActualizacion;


    public int getNumeroDeLegajo() {
        return numeroDeLegajo;
    }

    public int getFechaUltimaActualizacion() {
        return fechaUltimaActualizacion;
    }

    public void setFechaUltimaActualizacion(int fechaUltimaActualizacion) {
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }

    public ClaseGenerica(int numeroDeLegajo, int fechaUltimaActualizacion) {
        this.numeroDeLegajo = numeroDeLegajo;
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }




}
