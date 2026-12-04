public class Inventario {

    private Mascotas[] animales = new Mascotas[50];
    private int contador = 0;

    public void insertar(Mascotas animal) {
        if (contador < animales.length) {
            animales[contador++] = animal;
        }
    }

    public void eliminar(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (animales[i].nombre.equals(nombre)) {
                for (int j = i; j < contador - 1; j++) {
                    animales[j] = animales[j + 1];
                }
                animales[--contador] = null;
                return;
            }
        }
    }

    public void vaciar() {
        for (int i = 0; i < contador; i++) {
            animales[i] = null;
        }
        contador = 0;
    }

    public void muestraLista() {
        for (int i = 0; i < contador; i++) {
            IO.println(animales[i].getClass() + ": " + animales[i].nombre);
        }
    }

    public void muestraAnimal(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (animales[i].nombre.equals(nombre)) {
                animales[i].muestra();
                return;
            }
        }
        IO.println("No existe " + nombre);
    }

    public void muestraTodos() {
        for (int i = 0; i < contador; i++) {
            animales[i].muestra();
        }
    }
}
