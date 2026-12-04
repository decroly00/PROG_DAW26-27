import java.util.Scanner;

public class MiUtils {
    public static int leerIntPant (String mensaje){
        Scanner scan = new Scanner(System.in);
        IO.println(mensaje);
        return scan.nextInt();
    }
    public static int leerIntJ (){
        Scanner scan = new Scanner(System.in);
        return scan.nextInt();
    }

    public static String leerTextoPant(String mensaje){
        Scanner scan = new Scanner(System.in);
        IO.println(mensaje);
        return scan.nextLine();
    }


}
