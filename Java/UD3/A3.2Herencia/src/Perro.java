import java.time.LocalDate;

public class Perro extends Mascotas {

    private String raza;
    private int pulgas;

    public Perro(String nombre, int edad, LocalDate fechaNacimiento, String raza, int pulgas) {
        super(nombre, edad, fechaNacimiento);
        this.raza = raza;
        this.pulgas = pulgas;
    }

    @Override
    public void muestra() {
        super.muestra();
        IO.println("Raza: " + raza + ", pulgas: " + pulgas);
    }

    @Override
    public void habla() {
        IO.println("¡Guau guau!");
    }
}
