package exercice4;

public class TestEmployes {
    public static void main(String[] args) {
        System.out.println("=== Test de la gestion des employés ===");
        
        // Déclaration et instanciation d'un ingénieur
        Ingenieur ingenieur = new Ingenieur("Alami", "Youssef", "youssef.alami@entreprise.ma", 
                                           "0612345678", 15000, "Développement Web");
        
        // Déclaration et instanciation d'un manager
        Manager manager = new Manager("Bennani", "Fatima", "fatima.bennani@entreprise.ma", 
                                    "0623456789", 20000, "Ressources Humaines");
        
        // Affichage des informations de l'ingénieur
        System.out.println("\n=== Informations de l'Ingénieur ===");
        ingenieur.afficherInformations();
        
        // Affichage des informations du manager
        System.out.println("\n=== Informations du Manager ===");
        manager.afficherInformations();
        
        // Démonstration du polymorphisme
        System.out.println("\n=== Test du polymorphisme ===");
        Employe[] employes = {ingenieur, manager};
        
        for (Employe emp : employes) {
            System.out.println("\nEmployé: " + emp.getPrenom() + " " + emp.getNom());
            System.out.println("Salaire calculé: " + emp.calculerSalaire() + " DH");
        }
    }
}