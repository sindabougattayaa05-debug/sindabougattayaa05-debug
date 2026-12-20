import java.util.Scanner;

public class NombresPremiers {
    public static int EstDivisible(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return (a % b == 0) ? 1 : 0;
    }

    public static boolean EstPremier(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d * d <= n; d++) {
            if (EstDivisible(n, d) == 1) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Donner un entier positif : ");
            n = sc.nextInt();
        } while (n <= 0);

        System.out.println("Nombres premiers entre 1 et " + n + " :");
        for (int i = 2; i <= n; i++) {
            if (EstPremier(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}
