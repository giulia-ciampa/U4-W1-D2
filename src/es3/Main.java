package es3;

import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("inserisci una stringa");
        String stringa = scanner.nextLine();

        while (!Objects.equals(stringa, ":q")) {

            String[] caratteri = stringa.split("");
            String risultato = String.join(",", caratteri);
            System.out.println(risultato);
            System.out.println("inserisci una nuova stringa");
            stringa = scanner.nextLine();

            if (Objects.equals(stringa, ":q")) {
                System.out.println("sei uscito dal gioco");

            }
        }

    }
}
