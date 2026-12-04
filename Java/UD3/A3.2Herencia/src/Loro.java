import java.time.LocalDate;

public class Loro extends Aves {

    private String origen;
    private String habla;

    public Loro(String nombre, int edad, LocalDate fechaNacimiento, String pico, boolean vuela,
                String origen, String habla) {
        super(nombre, edad, fechaNacimiento, pico, vuela);
        this.origen = origen;
        this.habla = habla;
    }

    @Override
    public void muestra() {
        super.muestra();
        IO.println("Origen: " + origen + ", habla: " + habla);
    }

    @Override
    public void habla() {
        IO.println(habla);
    }

    public void saluda() {
        IO.println("¡Hola! Soy " + nombre);
    }

    @Override
    public void volar() {
        super.volar();
    }
}
