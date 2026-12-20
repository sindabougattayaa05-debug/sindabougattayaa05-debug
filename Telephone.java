public class Telephone extends Appareil {
    private int ram;
    private int stockage;

    public Telephone(String nom, int ram, int stockage) {
        super(nom, 0);
        this.ram = ram;
        this.stockage = stockage;
    }

    @Override
    public double calculerPrix() {
        return ram * 20 + stockage * 2;
    }
}
