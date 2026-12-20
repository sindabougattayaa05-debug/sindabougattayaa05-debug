public class Image extends Fichier {
    public Image(String nom, double tailleKo) {
        super(nom, tailleKo);
    }

    @Override
    public void afficher() {
        System.out.println("Affichage de l'image : " + nom);
    }
}
