package dz.khaled.benakdour.recursion.example;

public class Recursion {
    public static void main(String[] args) {
        System.out.println("--- Démonstration de la Récursivité ---");

        // --- Example 1: Calculating factorials ---
        System.out.println("\n1. Factorielle de 5 :");
        // The factorial of 5 (5!) = 5 * 4 * 3 * 2 * 1 = 120
        int nombreFactorielle = 5;
        int resultatRecursif = factorielleRecursive(nombreFactorielle);
        int resultatIteratif = factorielleIterative(nombreFactorielle);

        System.out.println("   Résultat récursif : " + resultatRecursif);
        System.out.println("   Résultat itératif : " + resultatIteratif);
        System.out.println("   Les deux méthodes donnent le même résultat.");

        // --- Example 2: Fibonacci sequence ---
        System.out.println("\n2. Série de Fibonacci (10 premiers termes) :");
        // The sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacciRecursive(i) + " ");
        }
        System.out.println("\n");
    }
    /**
     * Example 1: Factorial using RECURSION
     * Follows 3 steps:
     * 1. Base case: if n <= 1, return 1.
     * 2. Recursive step: n * factorial(n-1).
     * 3. Combination with if/else.
     */
    public static int factorielleRecursive(int n) {
        // Étape 1 : Base Case
        if (n <= 1) {
            return 1;
        }
        // Étape 2 & 3 : Recursion Step
        else {
            return n * factorielleRecursive(n - 1);
        }
    }

    /**
     * Example 1 (continued): Factorial using an ITERATIVE approach
     * Uses a for loop for comparison.
     */
    public static int factorielleIterative(int n) {
        int resultat = 1;
        for (int i = 2; i <= n; i++) {
            resultat *= i;
        }
        return resultat;
    }

    /**
     * Example 2: Fibonacci sequence using RECURSION
     * F(n) = F(n-1) + F(n-2)
     * Base case: F(0) = 0, F(1) = 1
     * WARNING: This method is very inefficient for large numbers!
     */
    public static int fibonacciRecursive(int n) {
        // Base Case
        if (n <= 1) {
            return n;
        }
        // Recursion Step
        else {
            return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
        }
    }


}