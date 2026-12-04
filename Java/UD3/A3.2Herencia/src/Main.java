import java.time.LocalDate;

void main() {
    Inventario inv = new Inventario();

    inv.insertar(new Perro("Rex", 3, LocalDate.of(2023, 2, 14), "Pastor alemán", 2));
    inv.insertar(new Gato("Michi", 5, LocalDate.of(2020, 6, 1), "Naranja", true));
    inv.insertar(new Loro("Paco", 2, LocalDate.of(2024, 1, 1), "curvo", true, "Amazonas", "¡Hola!"));
    inv.insertar(new Canario("Piolín", 1, LocalDate.of(2025, 3, 3), "corto", true, "Amarillo", "pío pío"));

    inv.muestraLista();
    IO.println("---");
    inv.muestraAnimal("Michi");
    IO.println("---");
    inv.muestraTodos();
    IO.println("---");
    inv.eliminar("Rex");
    inv.muestraLista();
    IO.println("---");
    inv.vaciar();
    inv.muestraLista();
}
