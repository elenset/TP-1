package exercice1;

public class Compte {
    private String numero;
    private double solde;
    private static int nbComptes = 0;
    
    // Constructeur sans parametres
    public Compte() {
        this.numero = "";
        this.solde = 0.0;
        nbComptes++;
    }
    
    // Getters et setters
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public double getSolde() {
        return solde;
    }
    
    public void setSolde(double solde) {
        this.solde = solde;
    }
    
    // Méthode pour déposer de l'argent
    public void deposer(double montant) {
        if (montant > 0) {
            this.solde += montant;
        }
    }
    
    // Méthode pour retirer de l'argent
    public void retirer(double montant) {
        if (montant > 0) {
            if (this.solde >= montant) {
                this.solde -= montant;
            } else {
                System.out.println("Erreur: Solde insuffisant pour effectuer ce retrait.");
            }
        }
    }
    
    // Méthode pour afficher les informations du compte
    public void afficherCompteInfo() {
        System.out.println("Numero de compte: " + this.numero);
        System.out.println("Solde actuel: " + this.solde + " DH");
    }
    
    // Méthode statique pour afficher le nombre de comptes créés
    public static void afficherNbComptes() {
        System.out.println("Nombre total de comptes créés: " + nbComptes);
    }
}