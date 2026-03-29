public class TestBanque {
    public static void main(String[] args) {
        // 1
        Banque banque = new Banque("MarocBank", 1500);

        // 2
        CompteBancaire c1 = new CompteBancaire("Younes", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000, 300);
        CompteBancaire c3 = new CompteBancaire("Amine", 1500, 400);

        // 3
        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);

        // 4
        c1.deposer(300);
        c1.retirer(1200);
        c2.virementVers(c3, 500);

        // 5
        banque.afficherTous();

        // 6
        System.out.println("Solde de c2 avec interets: " + c2.calculerSoldeAvecInterets() + " MAD");
        System.out.println("Solde de c2 avec interets + bonus: " + c2.calculerSoldeAvecInterets(0.015) + " MAD");

        // 7
        System.out.println("Nombre total de comptes crees: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'interet annuel: " + CompteBancaire.getTauxInteretAnnuel());
    }
}