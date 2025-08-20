package exercice5;

public abstract class Figure {
    protected String nom;
    
    // Constructeur avec paramètre
    public Figure(String nom) {
        this.nom = nom;
    }
    
    // Getter pour le nom
    public String getNom() {
        return nom;
    }
    
    // Méthodes abstraites
    public abstract double calculerAire();
    public abstract double calculerPerimetre();
    
    // Méthode pour afficher les détails de la figure
    public void afficherDetails() {
        System.out.println("=== " + nom + " ===");
        System.out.println("Aire: " + String.format("%.2f", calculerAire()) + " unités carrées");
        System.out.println("Périmètre: " + String.format("%.2f", calculerPerimetre()) + " unités");
    }
}