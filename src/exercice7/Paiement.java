package exercice7;

public class Paiement {
    protected double montant;
    protected String numeroTransaction;
    
    // Constructeur par défaut
    public Paiement() {
        this.montant = 0.0;
        this.numeroTransaction = "";
    }
    
    // Constructeur avec paramètres
    public Paiement(double montant, String numeroTransaction) {
        this.montant = montant;
        this.numeroTransaction = numeroTransaction;
    }
    
    // Getters et setters
    public double getMontant() {
        return montant;
    }
    
    public void setMontant(double montant) {
        this.montant = montant;
    }
    
    public String getNumeroTransaction() {
        return numeroTransaction;
    }
    
    public void setNumeroTransaction(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }
    
    // Méthode pour effectuer le paiement (sera redéfinie dans les sous-classes)
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("Paiement générique de " + montant + " DH effectué.");
        System.out.println("Numéro de transaction: " + numeroTransaction);
    }
}