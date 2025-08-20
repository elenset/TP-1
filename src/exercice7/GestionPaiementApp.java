package exercice7;

public class GestionPaiementApp {
    public static void main(String[] args) {
        System.out.println("=== APPLICATION DE GESTION DES PAIEMENTS ===\n");
        
        // Création des moyens de paiement
        CarteCredit carteCredit = new CarteCredit("TXN001", "1234567812345678", 
                                                 "Ahmed Bennani", "12/25");
        
        PayPal paypal = new PayPal("TXN002", "fatima.alami@email.com", "motdepasse123");
        
        // Création des commandes avec différents moyens de paiement
        Commande commande1 = new Commande(1250.50, carteCredit, "CMD001", 
                                         "Ordinateur portable + souris");
        
        Commande commande2 = new Commande(350.75, paypal, "CMD002", 
                                         "Livre de programmation Java");
        
        // Traitement des commandes - démonstration du polymorphisme
        System.out.println("Traitement des commandes...\n");
        
        // Le polymorphisme permet d'utiliser la même méthode processPayment()
        // pour différents types de moyens de paiement
        commande1.processPayment();
        
        commande2.processPayment();
        
        // Démonstration supplémentaire avec un tableau de commandes
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DÉMONSTRATION DU POLYMORPHISME");
        System.out.println("=".repeat(60));
        
        // Création d'autres moyens de paiement
        CarteCredit autreCarte = new CarteCredit("TXN003", "9876543298765432", 
                                               "Youssef El Amrani", "03/26");
        PayPal autrePaypal = new PayPal("TXN004", "khalid.berrada@email.com", "password456");
        
        Commande commande3 = new Commande(750.00, autreCarte, "CMD003", "Smartphone");
        Commande commande4 = new Commande(125.25, autrePaypal, "CMD004", "Accessoires");
        
        // Utilisation d'un tableau pour démontrer le polymorphisme
        Commande[] commandes = {commande1, commande2, commande3, commande4};
        
        System.out.println("Traitement de toutes les commandes en lot...\n");
        
        double totalVentes = 0;
        for (int i = 0; i < commandes.length; i++) {
            System.out.println("Traitement commande " + (i+1) + "/" + commandes.length + ":");
            commandes[i].processPayment();
            totalVentes += commandes[i].getMontantCommande();
            
            if (i < commandes.length - 1) {
                System.out.println("\n" + "-".repeat(30) + "\n");
            }
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RÉSUMÉ DES VENTES");
        System.out.println("=".repeat(50));
        System.out.println("Nombre total de commandes: " + commandes.length);
        System.out.println("Montant total des ventes: " + totalVentes + " DH");
        System.out.println("=".repeat(50));
    }
}