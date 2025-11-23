package dz.khaled.benakdour.recursion.challenge;

import java.util.Scanner;

/**
 * Write a Java program to count substrings with same first and last characters using recursion
 *
 * @Author : KHALED_BENKADOUR
 * @Email : BENKKADOUR.KHALED@GMAIL.COM
 * @DATE : (23/11/2025)
 * @TIME : (09:28)
 * @Project_Name : GESTION-CABINET-MEDICAL
 */
public class SameFirstAndLastCharacters {


    public static void main (String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        int n = str.length();
        System.out.print("Total substrings with same First and Last Characters : "+ CountSubstring(str, 0, n - 1, n));
    }
    static int CountSubstring(String str, int i, int j, int n)
    {
        if (n == 1) {
            return 1;
        }

        if (n <= 0) {
            return 0;
        }

        int res = CountSubstring(str, i+1, j, n-1) + CountSubstring(str, i, j-1, n-1) - CountSubstring(str, i+1, j-1, n-2);

        if (str.charAt(i) == str.charAt(j)) {
            res++;
        }
        return res;
    }

}
