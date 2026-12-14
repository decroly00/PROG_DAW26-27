package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Humanoide {
    private String nombre;
    private LocalDate fechaNacimiento;
    private String DEI;//(8 dígitos y una letra mayúscula)
    private String planetaOrigen;
    private String Nidentificacion;
//    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public Humanoide(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nidentificacion) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.DEI = DEI;
        this.planetaOrigen = planetaOrigen;
        this.Nidentificacion = nidentificacion;
    }
    public String calcularEdad() {
        int asd2 = LocalDate.now().getYear() - fechaNacimiento.getYear();
        return "" + asd2;
    }
}
