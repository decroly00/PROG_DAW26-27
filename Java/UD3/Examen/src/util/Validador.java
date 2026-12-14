package util;

import java.util.Scanner;

public class Validador {
    public static String leerTextoPatron(String patron) {
        String texto;
        Scanner scan = new Scanner(System.in);
        boolean isOk = false;
        do{
            scan = new Scanner(System.in);
            texto = scan.nextLine();
            isOk = texto.matches(patron);
            if(!isOk){
                IO.println("Formato no válido.");
            }
        }while(!isOk);
        return texto;
    }

}

