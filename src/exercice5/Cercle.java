package exercice5;

public class Cercle extends Figure {
    private double rayon;
    
    // Constructeur
    public Cercle(String nom, double rayon) {
        super(nom);
        this.rayon = rayon;
    }
    
    // Getter et setter pour le rayon
    public double getRayon() {
        return rayon;
    }
    
    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
    
    // Implémentation de calculerAire: π * rayon²
    @Override
    public double calculerAire() {
        return Math.PI * rayon * rayon;
    }
    
    // Implémentation de calculerPerimetre: 2 * π * rayon
    @Override
    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }
}