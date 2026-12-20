public class Video extends Fichier {
    public Video(String nom, double tailleKo) {
        super(nom, tailleKo);
    }

    @Override
    public void afficher() {
        System.out.println("Lecture de la vidéo : " + nom);
    }
}
