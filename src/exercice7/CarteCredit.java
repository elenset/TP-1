package exercice7;

public class CarteCredit extends Paiement {
    private String numeroCarte;
    private String nomPorteur;
    private String dateExpiration;
    
    // Constructeur par défaut
    public CarteCredit() {
        super();
        this.numeroCarte = "";
        this.nomPorteur = "";
        this.dateExpiration = "";
    }
    
    // Constructeur avec paramètres
    public CarteCredit(String numeroTransaction, String numeroCarte, String nomPorteur, String dateExpiration) {
        super(0.0, numeroTransaction);
        this.numeroCarte = numeroCarte;
        this.nomPorteur = nomPorteur;
        this.dateExpiration = dateExpiration;
    }
    
    // Getters et setters
    public String getNumeroCarte() {
        return numeroCarte;
    }
    
    public void setNumeroCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }
    
    public String getNomPorteur() {
        return nomPorteur;
    }
    
    public void setNomPorteur(String nomPorteur) {
        this.nomPorteur = nomPorteur;
    }
    
    public String getDateExpiration() {
        return dateExpiration;
    }
    
    public void setDateExpiration(String dateExpiration) {
        this.dateExpiration = dateExpiration;
    }
    
    // Redéfinition de la méthode effectuerPaiement
    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("=== Paiement par Carte de Crédit ===");
        System.out.println("Montant: " + montant + " DH");
        System.out.println("Carte: **** **** **** " + numeroCarte.substring(numeroCarte.length() - 4));
        System.out.println("Porteur: " + nomPorteur);
        System.out.println("Expiration: " + dateExpiration);
        System.out.println("Transaction ID: " + numeroTransaction);
        System.out.println("Paiement par carte de crédit traité avec succès!");
        System.out.println("Vérification bancaire en cours...");
        System.out.println("Paiement approuvé et validé.");
    }
}