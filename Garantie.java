public interface Garantie {
    double PRIX_GARANTIE = 50.0;

    default double ajouterGarantie(double prix) {
        return prix + PRIX_GARANTIE;
    }
}
