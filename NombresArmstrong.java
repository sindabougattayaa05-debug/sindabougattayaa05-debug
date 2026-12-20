import java.util.Scanner;

public class NombresArmstrong {
    // Version pour les nombres Armstrong a 3 chiffres.
    public static boolean estArmstrong(int n) {
        int somme = 0;
        int temp = n;
        while (temp > 0) {
            int chiffre = temp % 10;
            somme += chiffre * chiffre * chiffre;
            temp /= 10;
        }
        return somme == n;
    }

    public static int lectureN(Scanner sc) {
        int n;
        do {
            System.out.print("Donner une limite positive : ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = lectureN(sc);
        System.out.println("Nombres Armstrong entre 1 et " + n + " :");
        for (int i = 1; i <= n; i++) {
            if (estArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}
