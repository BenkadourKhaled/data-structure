package dz.khaled.benakdour.recursion.challenge;

import java.util.Scanner;

/**
 *  Write a Java program to find the sum of digits of a number using recursion
 *
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (18/11/2025)
 * @TIME : (10:26)
 */
public class SumDigit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Entrez un nombre entier : ");

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                SumDigit calculator = new SumDigit();
                int sumOfDigits = calculator.sumDigit(number);

                System.out.println("La somme des chiffres de " + number
                        + " est : " + sumOfDigits);
            } else {
                System.out.println("Erreur : Veuillez entrer un nombre entier valide !");
            }
        } finally {
            scanner.close();
        }
    }


    public int sumDigit(int n) {
        n = Math.abs(n);

        if (n == 0) {
            return 0;
        }

        return (n % 10) + sumDigit(n / 10);
    }
}