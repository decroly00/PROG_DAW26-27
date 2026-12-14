package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Escuadron {
    private String nombre;
    private String codigo; //las letras ESC y 5 dígitos
    private LocalDate fechaCreacion;
    private Comandante comandante;
    private int maxPilotos;// sin contar comandante
    private Piloto[] piloto;
    private static int contadorPilotos;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public Escuadron(String nombre, String codigo, LocalDate fechaCreacion, Comandante comandante, int maxPilotos) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaCreacion = fechaCreacion;
        this.comandante = comandante;
        this.maxPilotos = maxPilotos;
        this.piloto = new Piloto[maxPilotos];
    }

    @Override
    public String toString() {
        return "Escuadron{" +
                "nombre='" + nombre + '\'' +
                ", codigo='" + codigo + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", comandante=" + comandante +
                ", maxPilotos=" + maxPilotos +
                ", piloto=" + Arrays.toString(piloto) +
                '}' + "\n";
    }

    public String getCodigo() {
        return this.codigo;
    }
    public int getNumeroPilotos(){
        int asd = 0;
        for (int i = 0; i < this.piloto.length; i++) {
                if (this.piloto[i] != null) {
                    asd++;
            }
        }
        return asd;
    }
    public double calcularEficienciaMedia(){
        double asd = 0;
        int asd2 = 0;
        for (int i = 0; i < this.piloto.length; i++) {
            if (this.piloto[i] != null) {
                asd += this.piloto[i].calcularEficiencia();
                asd2++;
            }
        }
        return asd / asd2;
    }
    public void crearPiloto(String nombre, String fechaNacimiento, String DEI, String planetaorigen,TipoNave tipo, Rango rango){
        piloto[contadorPilotos] = new Piloto(nombre, LocalDate.parse(fechaNacimiento, formatter), DEI, planetaorigen, "Nº " + contadorPilotos , tipo, rango,"ASD");
    }
}
