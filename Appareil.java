public abstract class Appareil implements Comparable<Appareil> {
    protected String nom;
    protected double prix;

    public Appareil(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() { return nom; }
    public double getPrix() { return prix; }

    public abstract double calculerPrix();

    @Override
    public int compareTo(Appareil autre) {
        return this.nom.compareToIgnoreCase(autre.nom);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Appareil)) return false;
        Appareil autre = (Appareil) obj;
        return nom.equalsIgnoreCase(autre.nom);
    }

    @Override
    public String toString() {
        return nom + " : " + calculerPrix() + " DT";
    }
}
