import model.*;
import util.Validador;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    /*
    No se pregunta por el tipo de nave
    */
    Scanner scan;
    boolean aux = true;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String string1;
    String string2;
    String string3;
    String string4;
    String string5;
    String string6;
    String string7;
    String string8;
    int int1;
    int int2;
    boolean ok;
    // crear FLOTA rebelde
    scan = new Scanner(System.in);
    IO.println("Introduce nombre del escuadron:");
    string1 = scan.nextLine();
    IO.println("Introduce el codigo del escuadron:");
    ok = false;
    do {
        IO.println("Dos letras mayúsculas, un guion, 3 dígitos y una letra mayúscula; p. ej. AL-042X)");
        scan = new Scanner(System.in);
        string2 = scan.nextLine();
        ok = string2.matches("[A-Z]{2}[-]{1}[0-9]{3}[A-Z]{1}");
    }while(!ok);
    IO.println("Introduce el numero maximo de escuadrones (1-9)");
    string3 = Validador.leerTextoPatron("[1-9]{1}");
    int1 = Integer.parseInt(string3);
    Comandante[]  comandante = new Comandante[int1+1];
    int contadorComandantes = 0;
    // crear COMANDANTE almirante para FLOTA rebelede
    IO.println("Introduce el nombre del almirante:");
    scan = new Scanner(System.in);
    string4 = scan.nextLine();
    IO.println("Introduce la fecha de nacimiento");
    scan = new Scanner(System.in);
    IO.println("Formato de fecha: DD/MM/YYYY");
    string5 = Validador.leerTextoPatron("[0-9]{2}[/]{1}[0-9]{2}[/]{1}[0-9]{4}");
    IO.println("Introduce el DEI del almirante:");
    scan = new Scanner(System.in);
    IO.println("Formato DEI: 01234567A");
    string6 = Validador.leerTextoPatron("[0-9]{8}[A-Z]{1}");
    IO.println("Introduce el planeta de origen del Almirante:");
    scan = new Scanner(System.in);
    string7 = scan.nextLine();
    string8 = "CMD-%4d" + contadorComandantes;
    // PREGUNTAR TIPO
    comandante[contadorComandantes] = new Comandante(string4, LocalDate.parse(string5, formatter),string6, string7, string8, TipoNave.CAZA, Rango.ALMIRANTE,"ASD" );
    contadorComandantes++;
    Flota rebelde = new Flota(string1, string2, LocalDate.now(), comandante[0], int1);
    do {


        String opcion;
        scan = new Scanner(System.in);
        imprimirMenu();
        opcion = scan.nextLine();
        switch (opcion) {

            case "1" -> {
                IO.println("Introduce el nombre del comandante del escuadron que desea crear:");
                scan = new Scanner(System.in);
                string1 = scan.nextLine();
                IO.println("Introduce la fecha de nacimiento");
                scan = new Scanner(System.in);
                IO.println("Formato de fecha: DD/MM/YYYY");
                string2 = Validador.leerTextoPatron("[0-9]{2}[/]{1}[0-9]{2}[/]{1}[0-9]{4}");
                IO.println("Introduce el DEI del comandante:");
                scan = new Scanner(System.in);
                IO.println("Formato DEI: 01234567A");
                string3 = Validador.leerTextoPatron("[0-9]{8}[A-Z]{1}");
                IO.println("Introduce el planeta de origen del comandante:");
                scan = new Scanner(System.in);
                string4 = scan.nextLine();
                string5 = "CMD-%4d" + contadorComandantes;
                // PREGUNTAR TIPO
                IO.println("Introduce el nombre del escuadron");
                string7 = scan.nextLine();
                IO.println("Introduce el codigo del escuadron (5 digitos):");
                string8 = "ESC" + Validador.leerTextoPatron("[0-9]{5}");
                IO.println("Introduce el numero máximo de pilotos:");
                scan = new Scanner(System.in);
                string6 = Validador.leerTextoPatron("[1-9]{1}");
                int1 = Integer.parseInt(string6);
                comandante[contadorComandantes] = new Comandante(string1, LocalDate.parse(string2, formatter), string3, string4, string5, TipoNave.CAZA, Rango.CAPITAN,"ASD" );
                rebelde.registrarEscuadron(new Escuadron(string7, string8, LocalDate.now(),comandante[contadorComandantes], int1));
                contadorComandantes++;
            }
            case "2" -> {
                IO.println("Introduce el codigo del escuadron al que desea añadir un piloto");
                scan = new Scanner(System.in);
                string1 = scan.nextLine();
                IO.println("Introduce el nombre del piloto:");
                scan = new Scanner(System.in);
                string2 = scan.nextLine();
                IO.println("Introduce la fecha de nacimiento (DD/MM/YYYY):");
                scan = new Scanner(System.in);
                string3 = Validador.leerTextoPatron("[0-9]{2}[/]{1}[0-9]{2}[/]{1}[0-9]{4}");
                IO.println("Introduce el DEI del piloto:");//verificar que no se repita
                scan = new Scanner(System.in);
                string4 = Validador.leerTextoPatron("[0-9]{8}[A-Z]{1}");
                IO.println("Introduce el planeta de origen del piloto:");
                scan = new Scanner(System.in);
                string5 = scan.nextLine();
                IO.println(rebelde.crearPiloto(string1, string2, string3, string4, string5, TipoNave.CAZA, Rango.CADETE));
            }
            case "3" -> {
                IO.println(rebelde.calcularPersonal());
            }
            case "4" -> {
                IO.println("Introduce el codigo del escuadron:");
                scan = new Scanner(System.in);
                string1 = scan.nextLine();
                string2 = rebelde.buscarEscuadronPorCodigo(string1);
                if (string2 != null) {
                    IO.println(string2);
                } else {
                    IO.println("El escuadron no existe");
                }
            }
            case "5" -> {
                IO.println(rebelde.mostrarEscuadrones());
            }
            case "6" -> {
                IO.println(rebelde.mostrarTodo());
            }
            case "7" -> {
                IO.println(rebelde.mostrarEstadisticas());
            }
            case "8" -> {
                // if pilotos de ambos escuadrones llenos crear piloto auxiliar, copiar piloto de escuadron 1 a aux, sobreescribir piloto escuadron 2 a donde esta el piloto del escuadron 1, sobreescribir aux a piloto escuadron 2
            }
            case "9" -> {
            // COGER PILOTO DE ESCUADRON --> COPIAR A ARRAY RESERVA PILOTO ---> EN ESCUADRON MOVER ULTIMO AÑADIDO A HUECO FALTANTE

            }
            case "10" -> {
                aux = false;
                IO.println("El programa se cerrará.");
            }
        }
    } while (aux);
}
private static void imprimirMenu() {
    IO.println("=====MENU=====");
    IO.println(
            "1. Crear escuadrón\n" +
                    "2. Crear y Asignar piloto a un escuadrón\n" +
                    "3. Mostrar el número total de personal de la flota\n" +
                    "4. Mostrar informacion de un escuadrón (por código)\n" +
                    "5. Mostrar informacion de todos los escuadrones\n" +
                    "6. Mostrar informacion de toda la flota\n" +
                    "7. Mostrar estadísticas de la flota\n" +
                    "8. Promocionara un piloto (de entre todos los escuadrones y la reserva)\n" +
                    "9. Mover un piloto a la reserva.\n" +
                    "10. Salir\n");
}