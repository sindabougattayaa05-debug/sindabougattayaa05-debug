import java.util.Scanner;

public class SommeDesCarres {
    public static int lectureN(Scanner sc) {
        int n;
        do {
            System.out.print("Donner un entier positif : ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    public static int calculeSomme(int n) {
        int somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += i * i;
        }
        return somme;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = lectureN(sc);
        System.out.println("Somme des carres = " + calculeSomme(n));
        sc.close();
    }
}
