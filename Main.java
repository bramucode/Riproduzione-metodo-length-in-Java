// riproduzione del metodo .length() sulle stringhe

import java.util.Scanner;

public class Main {

    static int strLength(String str) {
        int contatore = 0;
        char[] strArray = str.toCharArray();

        // ciclo foreach
        for(char lettera: strArray) {
            contatore++;
        }

        return contatore;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci una stringa di testo");
        String stringa = scanner.nextLine();

        int lunghezza = strLength(stringa);
        System.out.println(lunghezza);
    }
}