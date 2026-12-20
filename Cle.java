public class Cle {
    private static final double CAPACITE_MAX = 10000.0;
    private Fichier[] fichiers = new Fichier[30];
    private int nombreFichiers = 0;

    public boolean ajouter(Fichier fichier) {
        if (fichier == null || nombreFichiers >= fichiers.length
                || fichier.getTailleKo() > getEspaceLibre()) {
            return false;
        }
        fichiers[nombreFichiers++] = fichier;
        return true;
    }

    public boolean supprimer(String nom) {
        for (int i = 0; i < nombreFichiers; i++) {
            if (fichiers[i].getNom().equalsIgnoreCase(nom)) {
                for (int j = i; j < nombreFichiers - 1; j++) {
                    fichiers[j] = fichiers[j + 1];
                }
                fichiers[--nombreFichiers] = null;
                return true;
            }
        }
        return false;
    }

    public double getEspaceUtilise() {
        double total = 0;
        for (int i = 0; i < nombreFichiers; i++) total += fichiers[i].getTailleKo();
        return total;
    }

    public double getEspaceLibre() {
        return CAPACITE_MAX - getEspaceUtilise();
    }

    public void afficherFichiers() {
        for (int i = 0; i < nombreFichiers; i++) fichiers[i].afficher();
    }

    public void afficherImages() {
        for (int i = 0; i < nombreFichiers; i++) {
            if (fichiers[i] instanceof Image) fichiers[i].afficher();
        }
    }

    public int calculerPagesImprimables() {
        int total = 0;
        for (int i = 0; i < nombreFichiers; i++) {
            if (fichiers[i] instanceof Texte) {
                total += ((Texte) fichiers[i]).getNombrePages();
            }
        }
        return total;
    }
}
