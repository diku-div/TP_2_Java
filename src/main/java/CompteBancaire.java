public class CompteBancaire {
    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

 
    private static int prochainNumero = 1;

    
    public CompteBancaire() {
        this.numero = prochainNumero++;
        this.titulaire = "Inconnu";
        this.solde = 0.0;
        this.decouvertAutorise = 0.0;
        nbComptes++;
    }

    
    public CompteBancaire(String titulaire, double soldeInitial, double decouvertAutorise) {
        this.numero = prochainNumero++;
        setTitulaire(titulaire);
        this.solde = soldeInitial;
        setDecouvertAutorise(decouvertAutorise);
        nbComptes++;
    }

    
    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public static int getNbComptes() {
        return nbComptes;
    }

    public static double getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }

    // Setters 
    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.trim().isEmpty()) {
            this.titulaire = titulaire;
        } else {
            System.out.println("Titulaire invalide.");
            this.titulaire = "Inconnu";
        }
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        } else {
            System.out.println("Decouvert invalide.");
            this.decouvertAutorise = 0.0;
        }
    }

    public static void setTauxInteretAnnuel(double taux) {
        if (taux >= 0) {
            tauxInteretAnnuel = taux;
        } else {
            System.out.println("Taux d'interet invalide.");
        }
    }

    // Methode afficher
    public void afficher() {
        System.out.println("Numero: " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde + " MAD");
        System.out.println("Decouvert autorise: " + decouvertAutorise + " MAD");
        System.out.println("----------------------------");
    }

    // Depot
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de depot invalide.");
        }
    }

    // Retrait
    public void retirer(double montant) {
        if (montant > 0 && montant <= solde + decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Retrait refuse.");
        }
    }

    // Virement
    public void virementVers(CompteBancaire autre, double montant) {
        if (autre == null) {
            System.out.println("Virement impossible : compte destinataire invalide.");
            return;
        }

        if (montant > 0 && montant <= this.solde + this.decouvertAutorise) {
            this.retirer(montant);
            autre.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    // Calcul avec interets sans parametre
    public double calculerSoldeAvecInterets() {
        return solde + (solde * tauxInteretAnnuel);
    }

    // Calcul avec interets + bonus
    public double calculerSoldeAvecInterets(double bonus) {
        return solde + (solde * (tauxInteretAnnuel + bonus));
    }
}