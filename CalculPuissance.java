import java.util.Scanner;

public class CalculPuissance {
    public static double lectureX(Scanner sc) {
        System.out.print("Donner la base x : ");
        return sc.nextDouble();
    }

    public static int lectureN(Scanner sc) {
        int n;
        do {
            System.out.print("Donner un exposant positif ou nul : ");
            n = sc.nextInt();
        } while (n < 0);
        return n;
    }

    public static double puissance(double x, int n) {
        double resultat = 1;
        for (int i = 0; i < n; i++) {
            resultat *= x;
        }
        return resultat;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = lectureX(sc);
        int n = lectureN(sc);
        System.out.println(x + " ^ " + n + " = " + puissance(x, n));
        sc.close();
    }
}
