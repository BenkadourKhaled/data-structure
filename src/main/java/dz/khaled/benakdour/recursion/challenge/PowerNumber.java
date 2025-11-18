package dz.khaled.benakdour.recursion.challenge;

import java.util.Scanner;

/**
 * Write a Java program to calculate the power of a number using recursion
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (18/11/2025)
 * @TIME : (11:17)
 * @Project_Name : GESTION-CABINET-MEDICAL
 */
public class PowerNumber {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an integer number : ");
        int number = scanner.nextInt();
        System.out.println("Enter the power of this number : ");
        int power = scanner.nextInt();

        int powerResult = powerNumber(number, power);
        System.out.println("The power of this number is " + powerResult);
    }

    private static int powerNumber(int number, int power) {

        if (power == 1) {
            return number;
        }
        if (power == 0) {
            return 1;
        }

        return number * powerNumber(number , power - 1);
    }


}
