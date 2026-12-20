public class Accessoire extends Appareil {
    public Accessoire(String nom, double prix) {
        super(nom, prix);
    }

    @Override
    public double calculerPrix() {
        return prix;
    }
}
