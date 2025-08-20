package exercice5;

public class TestFigures {
    public static void main(String[] args) {
        System.out.println("=== Test des figures géométriques ===\n");
        
        // Création d'un cercle
        Cercle cercle = new Cercle("Cercle Rouge", 5.0);
        
        // Création d'un rectangle
        Rectangle rectangle = new Rectangle("Rectangle Bleu", 8.0, 4.0);
        
        // Création d'un triangle
        Triangle triangle = new Triangle("Triangle Vert", 3.0, 4.0, 5.0);
        
        // Affichage des détails de chaque figure
        cercle.afficherDetails();
        System.out.println();
        
        rectangle.afficherDetails();
        System.out.println();
        
        triangle.afficherDetails();
        System.out.println();
        
        // Test du polymorphisme avec un tableau de figures
        System.out.println("=== Test du polymorphisme ===\n");
        Figure[] figures = {cercle, rectangle, triangle};
        
        double aireTotal = 0;
        double perimetreTotal = 0;
        
        for (Figure figure : figures) {
            System.out.println("Figure: " + figure.getNom());
            System.out.println("Aire: " + String.format("%.2f", figure.calculerAire()));
            System.out.println("Périmètre: " + String.format("%.2f", figure.calculerPerimetre()));
            System.out.println("---");
            
            aireTotal += figure.calculerAire();
            perimetreTotal += figure.calculerPerimetre();
        }
        
        System.out.println("Aire totale de toutes les figures: " + String.format("%.2f", aireTotal));
        System.out.println("Périmètre total de toutes les figures: " + String.format("%.2f", perimetreTotal));
    }
}