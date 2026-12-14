package model;

import java.time.LocalDate;

public class Piloto extends Humanoide {
    private TipoNave tipo;
    private Rango rango;
    private int idPiloto;
    private String indicativo;
    private int horasVuelo;
    private double punteria;
    private double maniobra;
    private static int contador = 0;



        public Piloto(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String nidentificacion, TipoNave tipo, Rango rango, String indicativo) {
            super(nombre, fechaNacimiento, DEI, planetaOrigen, nidentificacion);
        this.tipo = tipo;
        this.rango = rango;
        this.idPiloto = contador;
        this.indicativo = indicativo;
        this.horasVuelo = 0;
        this.punteria = 0;
        this.maniobra = 0;
        contador++;
    }
    public double calcularEficiencia() {
        return (this.punteria + this.maniobra)/2 + Math.min(this.horasVuelo/100.0,10);
    }

    public static int getContador() {
        return contador;
    }

    @Override
    public String toString() {
        return "Piloto{" +
                "tipo=" + tipo +
                ", rango=" + rango +
                ", idPiloto=" + idPiloto +
                ", indicativo='" + indicativo + '\'' +
                ", horasVuelo=" + horasVuelo +
                ", punteria=" + punteria +
                ", maniobra=" + maniobra +
                '}';
    }
}
