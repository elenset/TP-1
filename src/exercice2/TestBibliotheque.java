package exercice2;

public class TestBibliotheque {
    public static void main(String[] args) {
        System.out.println("=== Test de l'application Bibliothèque ===");
        
        // Déclaration et instanciation d'un adhérent
        Adherent adherent = new Adherent("Bennani", "Ahmed", "ahmed.bennani@gmail.com", 
                                       "0612345678", 25, 1001);
        
        // Déclaration et instanciation d'un auteur
        Auteur auteur = new Auteur("Chraibi", "Driss", "driss.chraibi@email.com", 
                                 "0623456789", 45, 501);
        
        // Déclaration et instanciation d'un livre écrit par cet auteur
        Livre livre = new Livre(9780123456789L, "Les Boucs", auteur);
        
        // Affichage des informations de l'adhérent
        System.out.println("\n=== Informations de l'Adhérent ===");
        System.out.println(adherent.toString());
        
        // Affichage des informations du livre
        System.out.println("\n=== Informations du Livre ===");
        System.out.println(livre.toString());
    }
}