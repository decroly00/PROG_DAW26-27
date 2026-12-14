package model;

import java.time.LocalDate;
import java.util.Arrays;

public class Flota {
    private String nombre;
    private String codigo;//(dos letras mayúsculas, un guion, 3 dígitos y una letra mayúscula; p. ej. AL-042X)
    private LocalDate fechaCreacion;
    private Comandante almirante;
    private int maxEscuadrones;
    private Escuadron[] escuadron;
    private Piloto[] reserva;
    private int contadorEscuadrones;

    public Flota(String nombre, String codigo, LocalDate fechaCreacion, Comandante almirante, int maxEscuadrones) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaCreacion = fechaCreacion;
        this.almirante = almirante;
        this.maxEscuadrones = maxEscuadrones;
        this.escuadron = new Escuadron[maxEscuadrones];
        this.reserva = new Piloto[10];
    }

    public String registrarEscuadron(Escuadron e) {
        if (this.contadorEscuadrones < this.maxEscuadrones) {
            this.escuadron[this.contadorEscuadrones] = e;
            this.contadorEscuadrones++;
        } else {
            return "Se ha llegado al limite de escuadrones";
        }

        return "Creado correctamente";
    }
    public String mostrarTodo(){
        return this.toString() + Arrays.toString(escuadron);
    }
    public String mostrarEscuadrones(){
        return Arrays.toString(escuadron);
    }
    public String buscarEscuadronPorCodigo(String codigo){
        int index = 0;
        boolean existe = false;
        for (int i = 0; i < this.escuadron.length; i++) {
            if (this.escuadron[i] != null){
                if(this.escuadron[i].getCodigo().equals(codigo)) {
                    index = i;
                    existe = true;
                    break;
                }
            }
        }
        if (existe) {
            return escuadron[index].toString();
        } else {
            return null;
        }
    }
    public int calcularPersonal(){
        int asd = 0;
        for (int i = 0; i < this.escuadron.length; i++) {
            if (this.escuadron[i] != null) {
                asd += this.escuadron[i].getNumeroPilotos();
            }
        }
        for (int i = 0; i < this.reserva.length; i++) {
            if (this.reserva[i] != null) {
                asd++;
            }
        }
        return asd;
    }
    public String mostrarEstadisticas(){
        String texto = "";
        double asd = 0;
        int asd1 = 0;
        double asd2 = 0;
        for (int i = 0; i < this.escuadron.length; i++) {
            asd = 0;
            asd1 = 0;
            asd2 = 0;
            if (this.escuadron[i] != null) {
                asd += this.escuadron[i].calcularEficienciaMedia();
                asd1++;
                asd2 = asd / asd1;
                texto += "Eficiencia media del escuadron " + this.escuadron[i].getCodigo() + ": " + asd2 + "\n";
            }
        }
        return texto;
    }
    public String crearPiloto(String codigoEsc, String nombre, String fechaNacimiento, String DEI, String planetaorigen,TipoNave tipo, Rango rango){
        int index = 0;
        boolean existe = false;
        for (int i = 0; i < this.escuadron.length; i++) {
            if (this.escuadron[i] != null){
                if(this.escuadron[i].getCodigo().equals(codigoEsc)) {
                    index = i;
                    existe = true;
                    break;
                }
            }
        }
        if (existe) {
            escuadron[index].crearPiloto(nombre, fechaNacimiento, DEI, planetaorigen, tipo, rango);
            return "Creado correctamente";
        } else {
            return "No existe el escuadron";
        }
    }

    @Override
    public String toString() {
        return "Flota{" +
                "nombre='" + nombre + '\'' +
                ", codigo='" + codigo + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", almirante=" + almirante +
                ", maxEscuadrones=" + maxEscuadrones +
                ", escuadron=" + Arrays.toString(escuadron) +
                ", reserva=" + Arrays.toString(reserva) +
                '}';
    }
}
