package exercice1;

public class TestCompte {
    public static void main(String[] args) {
        // Créer un premier compte
        Compte compte1 = new Compte();
        compte1.setNumero("CPT001");
        
        System.out.println("=== Test du compte bancaire ===");
        
        // Afficher les informations initiales
        System.out.println("\nInformations initiales:");
        compte1.afficherCompteInfo();
        
        // Effectuer un dépôt
        System.out.println("\nDépôt de 1000 DH:");
        compte1.deposer(1000.0);
        compte1.afficherCompteInfo();
        
        // Effectuer un autre dépôt
        System.out.println("\nDépôt de 500 DH:");
        compte1.deposer(500.0);
        compte1.afficherCompteInfo();
        
        // Effectuer un retrait valide
        System.out.println("\nRetrait de 300 DH:");
        compte1.retirer(300.0);
        compte1.afficherCompteInfo();
        
        // Tenter un retrait supérieur au solde
        System.out.println("\nTentative de retrait de 2000 DH:");
        compte1.retirer(2000.0);
        compte1.afficherCompteInfo();
        
        // Créer un deuxième compte pour tester le compteur
        Compte compte2 = new Compte();
        compte2.setNumero("CPT002");
        
        // Afficher le nombre total de comptes
        System.out.println("\n");
        Compte.afficherNbComptes();
    }
}