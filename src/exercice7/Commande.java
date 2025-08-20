package exercice7;

public class Commande {
    private double montantCommande;
    private Paiement moyenPaiement;
    private String numeroCommande;
    private String description;
    
    // Constructeur
    public Commande(double montantCommande, Paiement moyenPaiement, String numeroCommande, String description) {
        this.montantCommande = montantCommande;
        this.moyenPaiement = moyenPaiement;
        this.numeroCommande = numeroCommande;
        this.description = description;
    }
    
    // Getters et setters
    public double getMontantCommande() {
        return montantCommande;
    }
    
    public void setMontantCommande(double montantCommande) {
        this.montantCommande = montantCommande;
    }
    
    public Paiement getMoyenPaiement() {
        return moyenPaiement;
    }
    
    public void setMoyenPaiement(Paiement moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }
    
    public String getNumeroCommande() {
        return numeroCommande;
    }
    
    public void setNumeroCommande(String numeroCommande) {
        this.numeroCommande = numeroCommande;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    // Méthode utilisant le polymorphisme pour traiter le paiement
    public void processPayment() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("TRAITEMENT DE LA COMMANDE");
        System.out.println("=".repeat(50));
        System.out.println("Commande N°: " + numeroCommande);
        System.out.println("Description: " + description);
        System.out.println("Montant total: " + montantCommande + " DH");
        System.out.println();
        
        // Utilisation du polymorphisme - la méthode correcte sera appelée
        // selon le type réel de l'objet moyenPaiement
        moyenPaiement.effectuerPaiement(montantCommande);
        
        System.out.println("\nCommande traitée avec succès!");
        System.out.println("=".repeat(50));
    }
}