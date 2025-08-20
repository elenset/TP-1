package exercice3;

public class TestVehicules {
    public static void main(String[] args) {
        System.out.println("=== Test des véhicules ===");
        
        // Création d'une voiture
        Voiture voiture = new Voiture("BMW X3", 450000, "X3 xDrive", 2023);
        
        // Création d'une moto
        Moto moto = new Moto("Yamaha R1", 180000, "Yamaha", 200);
        
        // Création d'un avion
        Avion avion = new Avion("Boeing 737", 85000000, "Royal Air Maroc", 850);
        
        // Test de la voiture
        System.out.println("\n=== VOITURE ===");
        voiture.afficherInformations();
        voiture.emettreSon();
        
        // Test de la moto
        System.out.println("\n=== MOTO ===");
        moto.afficherInformations();
        moto.emettreSon();
        
        // Test de l'avion
        System.out.println("\n=== AVION ===");
        avion.afficherInformations();
        avion.emettreSon();
        
        // Test du polymorphisme
        System.out.println("\n=== Test du polymorphisme ===");
        Vehicule[] vehicules = {voiture, moto, avion};
        
        for (Vehicule v : vehicules) {
            System.out.println("\n--- " + v.getNom() + " ---");
            v.emettreSon();
        }
    }
}