package es1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //esercizio 1.1

        System.out.println("Scrivi una stringa ");
        String stringa = scanner.nextLine();
        boolean risultato = stringaPariDispari(stringa);

        System.out.println("Il risultato è: " + risultato);

        // esercizio 1.2
        System.out.println("scrivi un anno ");
        int anno = Integer.parseInt(scanner.nextLine());
        boolean annoInserito = annoBisestile(anno);

    }


    //metodo stringaPariDispari
    public static boolean stringaPariDispari(String stringa) {
        if (stringa.length() % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    //metodo annoBisestile

    public static boolean annoBisestile(int anno) {
        if (anno % 4 == 0 && anno % 100 != 0 || anno % 400 == 0) {
            System.out.println("l'anno è bisestile");
            return true;
        } else {
            System.out.println("l'anno NON è bisestile");
            return false;
        }
    }


}




