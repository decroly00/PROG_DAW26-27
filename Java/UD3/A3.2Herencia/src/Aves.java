import java.time.LocalDate;

public abstract class Aves extends Mascotas {

    protected String pico;
    protected boolean vuela;

    public Aves(String nombre, int edad, LocalDate fechaNacimiento, String pico, boolean vuela) {
        super(nombre, edad, fechaNacimiento);
        this.pico = pico;
        this.vuela = vuela;
    }

    @Override
    public void muestra() {
        super.muestra();
        IO.println("Pico: " + pico + ", vuela: " + vuela);
    }

    public void volar() {
        vuela = true;
        IO.println(nombre + " está volando");
    }
}
