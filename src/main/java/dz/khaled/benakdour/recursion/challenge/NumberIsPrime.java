package dz.khaled.benakdour.recursion.challenge;

import com.sun.source.doctree.EscapeTree;

import java.util.Scanner;

/**
 *  Write a Java program to check whether a given number is prime or not using recursion
 *
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (18/11/2025)
 * @TIME : (11:36)
 * @Project_Name : GESTION-CABINET-MEDICAL
 */
public class NumberIsPrime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter a number: ");
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                NumberIsPrime numberIsPrime = new NumberIsPrime();
                boolean isPrime = numberIsPrime.isPrime(number, 2);
                System.out.println("The number : " + number + " is prime : " + (isPrime ? "YES" : "NO"));
            }else {
                System.out.println("Invalid input, You must enter a positive number");
            }

        } finally {
            scanner.close();
        }



    }

    private boolean isPrime(int numberIsPrime, int divisor) {

        if (numberIsPrime < 2) {
            return false;
        }

        if (numberIsPrime == 2) {
            return true;
        }

        if (numberIsPrime % 2 == 0) {
            return false;
        }
        if (divisor * divisor > numberIsPrime) {
            return true;
        }
        return isPrime(numberIsPrime, divisor + 1);
    }

}
