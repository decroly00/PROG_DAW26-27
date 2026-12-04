import java.time.LocalDate;

public class Canario extends Aves {

    private String color;
    private String canta;

    public Canario(String nombre, int edad, LocalDate fechaNacimiento, String pico, boolean vuela,
                   String color, String canta) {
        super(nombre, edad, fechaNacimiento, pico, vuela);
        this.color = color;
        this.canta = canta;
    }

    @Override
    public void muestra() {
        super.muestra();
        IO.println("Color: " + color + ", canta: " + canta);
    }

    @Override
    public void habla() {
        IO.println(canta);
    }

    @Override
    public void volar() {
        super.volar();
    }
}
