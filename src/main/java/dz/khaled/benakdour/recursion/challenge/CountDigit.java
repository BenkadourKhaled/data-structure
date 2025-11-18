package dz.khaled.benakdour.recursion.challenge;
import java.util.Scanner;

/**
 * Programme pour compter les chiffres d'un nombre en utilisant la récursion
 *
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (16/11/2025)
 * @TIME : (15:03)
 * @Version : 2.0 (Améliorée)
 */
public class CountDigit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Entrez un nombre entier : ");

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                CountDigit counter = new CountDigit();
                int numberOfDigits = counter.countDigit(number);

                System.out.println("Le nombre " + number + " contient " + numberOfDigits + " chiffre(s).");
            } else {
                System.out.println("Erreur : Veuillez entrer un nombre entier valide !");
            }
        } finally {
            scanner.close();
        }
    }


    public int countDigit(int number) {
        number = Math.abs(number);

        if (number < 10) {
            return 1;
        }
        return 1 + countDigit(number / 10);
    }
}