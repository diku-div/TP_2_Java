public class Banque {
    private String nom;
    private CompteBancaire[] comptes;
    private int nbActuels;

    public Banque(String nom, int capaciteMax) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capaciteMax];
        this.nbActuels = 0;
    }

    public void ajouterCompte(CompteBancaire c) {
        if (c == null) {
            System.out.println("Compte invalide.");
            return;
        }

        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
            System.out.println("Compte ajoute avec succes a la banque " + nom + ".");
        } else {
            System.out.println("Impossible d'ajouter le compte : capacite maximale atteinte.");
        }
    }

    public void afficherTous() {
        System.out.println("=== Liste des comptes de la banque " + nom + " ===");
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }
}