
void main() {


    // revisar excepciones introducir letras en numeros, limites....


    Scanner scan;
    VideoDaw videoclub = null;
    String st1;
    String st2;
    String st3;
    int int1 = (int) (Math.random()*10000);
    int int2;
    IO.println(int1);

    Genero[] genero = Genero.values();
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("d/M/yyyy");
//         this.edad = LocalDate.now().getYear() - fechaNacimiento.getYear();
    boolean aux = true;
    do {


        String opcion;
        scan = new Scanner(System.in);
        imprimirMenu();
        opcion = scan.nextLine();
        switch (opcion) {

            case "1" -> { // registrar videoclub
                if (videoclub == null) {
                    st1 = MiUtils.leerTextoPant("Introduzca CIF");
                    st2 = MiUtils.leerTextoPant("Introduzca Dirección");

                    videoclub = new VideoDaw(st1, st2);

                } else {
                    IO.println("Ya está registrado el videoclub.");
                }
            }
            case "2" -> {// registrar pelicula
                // pendiente listar generos
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                st1 = MiUtils.leerTextoPant("Introduce nombre");
                IO.println("Escoja un genero");
                for (int i = 0; i < genero.length; i++) {
                    IO.println("Genero " + i + ":" + genero[i]);
                }
                videoclub.altaPelicula(st1, genero[MiUtils.leerIntJ()]);

            }
            case "3" -> { // registrar cliente
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                st1 = MiUtils.leerTextoPant("Introduzca DNI");
                st2 = MiUtils.leerTextoPant("Introduzca Nombre");
                st3 = MiUtils.leerTextoPant("Introduzca Dirección");
                IO.println("Introduzca fecha de nacimiento con el siguiente formato: dd/MM/yyyy");
                videoclub.altaCliente(st1, st2, st3, LocalDate.parse(scan.nextLine(), formato));

            }
            case "4" -> { // alquilar pelicula
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                IO.println(videoclub.getPeliculasRegistradas());
                int1 = MiUtils.leerIntPant("Introduce el ID de la pelicula.");
                IO.println(videoclub.getClientesRegistrados());
                int2 = MiUtils.leerIntPant("Introduce el ID del cliente.");
                IO.println(videoclub.alquilarPelicula(int1, int2));
            }
            case "5" -> { //devolver pelicula y revisar que no pasen 48h
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                IO.println(videoclub.getPeliculasRegistradas());
                int1 = MiUtils.leerIntPant("Introduce el ID de la pelicula.");
                IO.println(videoclub.getPeliculasRegistradas());
                int2 = MiUtils.leerIntPant("Introduce el ID del cliente.");
                IO.println(videoclub.devolverPelicula(int1, int2));

            }
            case "6" -> { // baja cliente
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                if (videoclub.getNClientes() != 0) {
                    IO.println(videoclub.getPeliculasRegistradas());
                    int2 = MiUtils.leerIntPant("Introduce el ID del cliente.");
                    videoclub.bajaCliente(int2);
                } else {
                    IO.println("No hay clientes registrados.");
                }
            }
            case "7" -> { // baja pelicula
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                if (videoclub.getNPeliculas() != 0) {
                    IO.println(videoclub.getPeliculasRegistradas());
                    int1 = MiUtils.leerIntPant("Introduce el ID de la pelicula.");
                    videoclub.bajaPelicula(int1);
                }
            }
            case "8" -> { // listar clientes
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                IO.println("Hay " + videoclub.getNClientes() + " clientes.");
                IO.println(videoclub.getClientesRegistrados());
            }
            case "9" -> { // listar peliculas
                if (videoclub == null) {
                    IO.println("no hay videoclub");
                    break;
                }
                IO.println("Hay " + videoclub.getNPeliculas() + " peliculas.");
                IO.println(videoclub.getPeliculasRegistradas());
            }
            case "10" -> {
                IO.println("El programa se cerrara");
                aux = false;

            }
            default -> {
                IO.println("Introduce una opción valida");
            }
        }
    } while (aux);
}

private static void imprimirMenu() {
    IO.println("=====MENU=====");
    IO.println(
            "1. Crear y Registrar VideoClub en la franquicia\n" +
                    "2. Registrar pelicula en el videoclub\n" +
                    "3. Crear y registrar cliente en videoclub\n" +
                    "4. Alquilar pelicula\n" +
                    "5. Devolver pellicula\n" +
                    "6. Dar de baja cliente\n" +
                    "7. Dar de baja pelicula\n" +
                    "8. Listar clientes\n" +
                    "9. Listar peliculas\n" +
                    "10. Salir\n");
}
