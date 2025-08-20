package exercice5;

public class Rectangle extends Figure {
    private double longueur;
    private double largeur;
    
    // Constructeur
    public Rectangle(String nom, double longueur, double largeur) {
        super(nom);
        this.longueur = longueur;
        this.largeur = largeur;
    }
    
    // Getters et setters
    public double getLongueur() {
        return longueur;
    }
    
    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }
    
    public double getLargeur() {
        return largeur;
    }
    
    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }
    
    // Implémentation de calculerAire: longueur * largeur
    @Override
    public double calculerAire() {
        return longueur * largeur;
    }
    
    // Implémentation de calculerPerimetre: 2 * (longueur + largeur)
    @Override
    public double calculerPerimetre() {
        return 2 * (longueur + largeur);
    }
}