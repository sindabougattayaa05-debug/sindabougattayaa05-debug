import java.util.LinkedList;
import java.util.Scanner;

public class ManipulationLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> liste = new LinkedList<>();

        int n;
        do {
            System.out.print("Donner le nombre d'elements : ");
            n = sc.nextInt();
        } while (n < 0);

        for (int i = 0; i < n; i++) {
            System.out.print("Donner l'element " + (i + 1) + " : ");
            liste.add(sc.nextInt());
        }

        System.out.println("Liste : " + liste);
        System.out.print("Donner la valeur a supprimer : ");
        int x = sc.nextInt();

        boolean supprime = liste.removeFirstOccurrence(x);
        if (supprime) {
            System.out.println("Premiere occurrence de " + x + " supprimee.");
        } else {
            System.out.println(x + " n'existe pas dans la liste.");
        }
        System.out.println("Liste finale : " + liste);
        sc.close();
    }
}
