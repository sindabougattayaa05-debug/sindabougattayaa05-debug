public class Texte extends Fichier implements Imprimable {
    private int nombrePages;

    public Texte(String nom, double tailleKo, int nombrePages) {
        super(nom, tailleKo);
        this.nombrePages = nombrePages;
    }

    public int getNombrePages() { return nombrePages; }

    @Override
    public void afficher() {
        System.out.println("Texte : " + nom + " (" + tailleKo + " Ko)");
    }

    @Override
    public void imprimer() {
        System.out.println("Impression de " + nom + " : " + nombrePages + " pages");
    }
}
