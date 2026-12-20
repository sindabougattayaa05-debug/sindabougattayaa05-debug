import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Boutique {
    private List<Appareil> stock = new ArrayList<>();

    public void ajouter(Appareil appareil) {
        stock.add(appareil);
    }

    public boolean supprimer(Appareil appareil) {
        return stock.remove(appareil);
    }

    public double calculerTotal() {
        double total = 0;
        for (Appareil a : stock) total += a.calculerPrix();
        return total;
    }

    public double calculerTotalAvecGarantie() {
        return calculerTotal() + stock.size() * Garantie.PRIX_GARANTIE;
    }

    public void afficherStockTrie() {
        Collections.sort(stock);
        for (Appareil a : stock) System.out.println(a);
    }

    public int compterAppareils() {
        return stock.size();
    }
}
