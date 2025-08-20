package exercice6;

public class GestionBibliothequeApp {
    public static void main(String[] args) {
        System.out.println("=== Application de Gestion de Bibliothèque ===\n");
        
        // Création des livres
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry");
        Livre livre2 = new Livre("Les Misérables", "Victor Hugo");
        
        // Création des DVDs
        DVD dvd1 = new DVD("Inception", "Christopher Nolan");
        DVD dvd2 = new DVD("Casablanca", "Michael Curtiz");
        
        // Création des utilisateurs
        Utilisateur utilisateur1 = new Utilisateur("Ahmed Bennani");
        Utilisateur utilisateur2 = new Utilisateur("Fatima Alami");
        
        System.out.println("=== Tests d'emprunt ===\n");
        
        // Test d'emprunt de livres
        utilisateur1.emprunterObjet(livre1);
        utilisateur2.emprunterObjet(livre2);
        
        System.out.println();
        
        // Test d'emprunt de DVDs
        utilisateur1.emprunterObjet(dvd1);
        utilisateur2.emprunterObjet(dvd2);
        
        System.out.println();
        
        // Test d'emprunt d'un objet déjà emprunté
        System.out.println("=== Test d'emprunt d'objet déjà emprunté ===\n");
        utilisateur2.emprunterObjet(livre1); // Déjà emprunté par utilisateur1
        
        System.out.println();
        
        // Test de retour
        System.out.println("=== Tests de retour ===\n");
        utilisateur1.retournerObjet(livre1);
        utilisateur2.retournerObjet(dvd2);
        
        System.out.println();
        
        // Test de retour d'un objet non emprunté
        System.out.println("=== Test de retour d'objet non emprunté ===\n");
        utilisateur1.retournerObjet(livre2); // Déjà retourné ou pas emprunté par cet utilisateur
        
        System.out.println();
        
        // Maintenant l'utilisateur2 peut emprunter le livre1
        System.out.println("=== Nouvel emprunt après retour ===\n");
        utilisateur2.emprunterObjet(livre1);
        
        System.out.println();
        
        // Affichage de l'état final des objets
        System.out.println("=== État final des objets ===\n");
        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(dvd1);
        System.out.println(dvd2);
    }
}