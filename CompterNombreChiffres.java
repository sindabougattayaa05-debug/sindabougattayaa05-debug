import java.util.Scanner;

public class CompterNombreChiffres {
    public static int lecture(Scanner sc) {
        int n;
        do {
            System.out.print("Donner un entier positif : ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    public static int compter(int n) {
        int compteur = 0;
        while (n > 0) {
            compteur++;
            n = n / 10;
        }
        return compteur;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = lecture(sc);
        System.out.println("Nombre de chiffres : " + compter(n));
        sc.close();
    }
}
