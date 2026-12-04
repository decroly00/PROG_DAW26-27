import java.time.LocalDate;

public class Gato extends Mascotas {

    private String color;
    private boolean peloLargo;

    public Gato(String nombre, int edad, LocalDate fechaNacimiento, String color, boolean peloLargo) {
        super(nombre, edad, fechaNacimiento);
        this.color = color;
        this.peloLargo = peloLargo;
    }

    @Override
    public void muestra() {
        super.muestra();
        IO.println("Color: " + color + ", pelo largo: " + peloLargo);
    }

    @Override
    public void habla() {
        IO.println("¡Miau!");
    }
}
