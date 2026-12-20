import java.util.Scanner;
import java.util.Stack;

public class GestionPile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> pile = new Stack<>();

        System.out.print("Combien d'elements ajouter ? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Donner un entier : ");
            pile.push(sc.nextInt());
        }

        System.out.println("Pile : " + pile);
        if (!pile.isEmpty()) {
            System.out.println("Sommet : " + pile.peek());
            System.out.println("Element retire : " + pile.pop());
        } else {
            System.out.println("La pile est vide.");
        }
        System.out.println("Pile apres suppression : " + pile);
        sc.close();
    }
}
