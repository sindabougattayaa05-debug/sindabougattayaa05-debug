public class Test {
    public static void main(String[] args) {
        Cle cle = new Cle();

        Texte document = new Texte("Cours Java", 500, 4);
        Image photo = new Image("Photo", 5);
        Video video = new Video("Video", 0);

        System.out.println(cle.ajouter(document));
        System.out.println(cle.ajouter(photo));
        System.out.println(cle.ajouter(video));

        System.out.println("Espace libre : " + cle.getEspaceLibre() + " Ko");
        System.out.println("Pages imprimables : " + cle.calculerPagesImprimables());

        cle.afficherImages();
        cle.supprimer("Photo");
        System.out.println("Espace libre après suppression : "
                + cle.getEspaceLibre() + " Ko");
    }
}
