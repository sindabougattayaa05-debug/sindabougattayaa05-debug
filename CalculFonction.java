import java.util.Scanner;

public class CalculFonction {
    public static double puissance(double x, int n) {
        double resultat = 1;
        for (int i = 0; i < n; i++) {
            resultat *= x;
        }
        return resultat;
    }

    public static long FACT(int n) {
        long resultat = 1;
        for (int i = 2; i <= n; i++) {
            resultat *= i;
        }
        return resultat;
    }

    // f(x,n) = somme de x^i / i!, pour i de 1 a n.
    public static double f(double x, int n) {
        double somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += puissance(x, i) / (double) FACT(i);
        }
        return somme;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner x : ");
        double x = sc.nextDouble();
        int n;
        do {
            System.out.print("Donner n (positif ou nul) : ");
            n = sc.nextInt();
        } while (n < 0);

        System.out.println("f(" + x + ", " + n + ") = " + f(x, n));
        sc.close();
    }
}
