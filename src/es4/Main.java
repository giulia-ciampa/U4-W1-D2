package es4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Secondi al lancio: ");
        int input = Integer.parseInt(scanner.nextLine());
        input = Math.abs(input); //Math.abs trasforma un numero negativo in positivo

        if (input > 20) {
            input = 20;
            System.out.println("Limite di sicurezza superato! Tempo forzato a 20 secondi.");
        }


        String reportFinale = countDown(input); //esecuzione metodo
        System.out.println(reportFinale);


    }

    public static String countDown(int input) {
        StringBuilder reportCuontDown = new StringBuilder(); //contenitore dove salvare sequenze di caratteri, parole
        //numeri, che si vogliono unire insieme un pezzetto alla volta.

        for (int i = input; i >= 1; i--) {

            if (i % 2 == 0) {
                reportCuontDown.append("[OK] Secondo ").append(i).append("\n"); //append è il metodo che incolla
            } else {
                reportCuontDown.append("[CHECK] Secondo ").append(i).append("\n"); // \n crea una nuova riga
            }

            if (i == 10) {
                reportCuontDown.append("--- SEPARAZIONE STADIO ---\n");
            }

            if (i == 1) {
                reportCuontDown.append("--- IGNITION ---\n");
            }


        }


        return reportCuontDown.toString();
    }
}
