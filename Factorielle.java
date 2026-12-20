import java.util.Scanner;

public class Factorielle {
    public static int lectureN(Scanner sc) {
        int n;
        do {
            System.out.print("Donner un entier positif ou nul : ");
            n = sc.nextInt();
        } while (n < 0);
        return n;
    }

    public static long factorielle(int n) {
        long resultat = 1;
        for (int i = 2; i <= n; i++) {
            resultat *= i;
        }
        return resultat;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = lectureN(sc);
        System.out.println(n + "! = " + factorielle(n));
        sc.close();
    }
}
