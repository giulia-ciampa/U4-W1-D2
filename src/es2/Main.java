package es2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("inserisci un numero tra 0 e 3");

        int numeriDaInserire = Integer.parseInt(scanner.nextLine());

        switch (numeriDaInserire) {
            case 0:
                System.out.println("hai inserito il numero zero");
                break;

            case 1:
                System.out.println("hai inserito il numero UNO");
                break;

            case 2:
                System.out.println("hai inserito il numero DUE");
                break;
            case 3:
                System.out.println("hai inserito il numero TRE");
                break;
            default:
                System.out.println("il numero da inserire deve essere compreso tra 0 e 3");

        }

    }


}
