package model;

import java.time.LocalDate;

public class Comandante extends Piloto {
    private String codComandante;// (String, generado aleatoriamente con el formato CMD- y 4 dígitos)
    private double estrategia;
    private double liderazgo;
    private static int t = (int) (Math.random()*10000);

    public Comandante(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nidentificacion, TipoNave tipo, Rango rango, String indicativo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, nidentificacion, tipo, rango, indicativo);
        this.codComandante = "CMD-" + t ;
        this.estrategia = 0;
        this.liderazgo = 0;
    }


    @Override
    public String toString() {
        return "Comandante{" +
                "codComandante='" + codComandante + '\'' +
                ", estrategia=" + estrategia +
                ", liderazgo=" + liderazgo +
                '}';
    }

    @Override
    public double calcularEficiencia() {
        double eficiencia = (estrategia + liderazgo)/2;
        eficiencia = (super.calcularEficiencia() + eficiencia)/2;
        return eficiencia;
    }
}
