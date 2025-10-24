import java.util.ArrayList;

public class Animal {

    private int id;
    private Fauna animal;
    private String raza;
    private int fechaNacimiento;
    private String nombre;
    private Duenio duenio;
    private ArrayList<ClaseGenerica> historial;



    public int getId() {
        return id;
    }

    public Fauna getAnimal() {
        return animal;
    }

    public String getRaza() {
        return raza;
    }

    public int getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Duenio getDuenio() {
        return duenio;
    }

    public void setDuenio(int dni, String nombre, String apellido, String email, int telefono) {
        this.duenio = new Duenio(dni, nombre, apellido, email, telefono);
    }


}
