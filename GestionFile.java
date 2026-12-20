import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class GestionFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> file = new LinkedList<>();

        System.out.print("Combien d'elements ajouter ? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Donner un entier : ");
            file.add(sc.nextInt());
        }

        System.out.println("File : " + file);
        if (!file.isEmpty()) {
            System.out.println("Premier element : " + file.peek());
            System.out.println("Element retire : " + file.poll());
        } else {
            System.out.println("La file est vide.");
        }
        System.out.println("File apres suppression : " + file);
        sc.close();
    }
}
