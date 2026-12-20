public abstract class Fichier {
    protected String nom;
    protected double tailleKo;

    public Fichier(String nom, double tailleKo) {
        this.nom = nom;
        this.tailleKo = tailleKo;
    }

    public String getNom() { return nom; }
    public double getTailleKo() { return tailleKo; }

    public abstract void afficher();
}
