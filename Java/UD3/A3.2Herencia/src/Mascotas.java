import java.time.LocalDate;

public abstract class Mascotas {

    protected String nombre;
    protected int edad;
    protected String estado = "vivo";
    protected LocalDate fechaNacimiento;

    public Mascotas(String nombre, int edad, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public void muestra() {
        IO.println(nombre + ", " + edad + " años, " + estado + ", nació el " + fechaNacimiento);
    }

    public void cumpleanos() {
        edad++;
    }

    public void morir() {
        estado = "muerto";
    }

    public abstract void habla();
}
