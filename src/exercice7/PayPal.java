package exercice7;

public class PayPal extends Paiement {
    private String adresseEmail;
    private String motDePasse;
    
    // Constructeur par défaut
    public PayPal() {
        super();
        this.adresseEmail = "";
        this.motDePasse = "";
    }
    
    // Constructeur avec paramètres
    public PayPal(String numeroTransaction, String adresseEmail, String motDePasse) {
        super(0.0, numeroTransaction);
        this.adresseEmail = adresseEmail;
        this.motDePasse = motDePasse;
    }
    
    // Getters et setters
    public String getAdresseEmail() {
        return adresseEmail;
    }
    
    public void setAdresseEmail(String adresseEmail) {
        this.adresseEmail = adresseEmail;
    }
    
    public String getMotDePasse() {
        return motDePasse;
    }
    
    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
    
    // Redéfinition de la méthode effectuerPaiement
    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("=== Paiement via PayPal ===");
        System.out.println("Montant: " + montant + " DH");
        System.out.println("Compte PayPal: " + adresseEmail);
        System.out.println("Transaction ID: " + numeroTransaction);
        System.out.println("Connexion à PayPal en cours...");
        System.out.println("Authentification réussie.");
        System.out.println("Paiement PayPal effectué avec succès!");
        System.out.println("Confirmation envoyée par email à " + adresseEmail);
    }
}