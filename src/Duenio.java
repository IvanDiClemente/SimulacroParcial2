import java.util.ArrayList;
import java.util.Objects;

public class Duenio {

    private String nombre;
    private String apellido;
    private int dni;
    private String email;
    private int telefono;



    public int getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }


    public Duenio(int dni, String nombre, String apellido, String email, int telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
    }


    @Override
    public String toString() {
        return "Duenio{ Nombre='" + nombre +
                ", Apellido='" + apellido +
                ", Dni=" + dni +
                ", Email='" + email +
                ", Telefono=" + telefono +
                " } ";
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Duenio duenio = (Duenio) o;
        return dni == duenio.dni;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(dni);
    }
}
