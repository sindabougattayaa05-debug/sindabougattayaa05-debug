public class Ordinateur extends Appareil {
    private int ram;
    private int stockage;

    public Ordinateur(String nom, int ram, int stockage) {
        super(nom, 0);
        this.ram = ram;
        this.stockage = stockage;
    }

    @Override
    public double calculerPrix() {
        return ram * 20 + stockage * 2;
    }
}
