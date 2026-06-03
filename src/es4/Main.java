package es4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("inserisci i secondi totali");
        int input = Integer.parseInt(scanner.nextLine());
        input = Math.abs(input);

        if (input > 20) {
            input = 20;
            System.out.println("Limite di sicurezza superato! Tempo forzato a 20 secondi.");
        }

        System.out.println("Inizio conto alla rovescia di " + input + " secondi...");

        for (int i = 0; i < input; i++) {

        }

    }

    public static String countDown(int input) {
        StringBuilder reportCuontDown = new StringBuilder();

        for (int i = input; i >= 1; i--) {
            if (i % 2 == 0) {
                System.out.println("[OK] Secondo " + i);
            } else {
                System.out.println("[CHECK] Secondo " + i);
            }
        }

        return reportCuontDown.toString();
    }


}
