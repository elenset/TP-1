package exercice5;

public class Triangle extends Figure {
    private double cote1;
    private double cote2;
    private double cote3;
    
    // Constructeur
    public Triangle(String nom, double cote1, double cote2, double cote3) {
        super(nom);
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
    }
    
    // Getters et setters
    public double getCote1() {
        return cote1;
    }
    
    public void setCote1(double cote1) {
        this.cote1 = cote1;
    }
    
    public double getCote2() {
        return cote2;
    }
    
    public void setCote2(double cote2) {
        this.cote2 = cote2;
    }
    
    public double getCote3() {
        return cote3;
    }
    
    public void setCote3(double cote3) {
        this.cote3 = cote3;
    }
    
    // Implémentation de calculerAire: utilisation de la formule de Héron
    @Override
    public double calculerAire() {
        double s = calculerPerimetre() / 2; // demi-périmètre
        return Math.sqrt(s * (s - cote1) * (s - cote2) * (s - cote3));
    }
    
    // Implémentation de calculerPerimetre: somme des trois côtés
    @Override
    public double calculerPerimetre() {
        return cote1 + cote2 + cote3;
    }
}