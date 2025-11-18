package dz.khaled.benakdour.recursion.challenge;

import java.util.Scanner;

/**
 * Write a Java program to reverse a given number using recursion
 *
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (18/11/2025)
 * @TIME : (11:00)
 */
public class ReverseNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Entrez un nombre entier : ");

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                ReverseNumber reverser = new ReverseNumber();

                int reversed = reverser.reverse(number);

                System.out.println("Nombre original : " + number);
                System.out.println("Nombre inversé  : " + reversed);
            } else {
                System.out.println("Erreur : Veuillez entrer un nombre entier valide !");
            }
        } finally {
            scanner.close();
        }
    }


    public int reverse(int number) {
        boolean isNegative = number < 0;
        number = Math.abs(number);
        int result = reverseRecursive(number, 0);
        return isNegative ? -result : result;
    }


    private int reverseRecursive(int number, int reversed) {
        if (number == 0) {
            return reversed;
        }

        int lastDigit = number % 10;
        reversed = reversed * 10 + lastDigit;

        return reverseRecursive(number / 10, reversed);
    }


}