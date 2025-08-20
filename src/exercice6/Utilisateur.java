package exercice6;

public class Utilisateur {
    private String nom;
    
    // Constructeur
    public Utilisateur(String nom) {
        this.nom = nom;
    }
    
    // Getter et setter
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    // Méthode pour emprunter un objet empruntable
    public void emprunterObjet(Empruntable objet) {
        System.out.println(nom + " tente d'emprunter un objet...");
        objet.emprunter();
    }
    
    // Méthode pour retourner un objet empruntable
    public void retournerObjet(Empruntable objet) {
        System.out.println(nom + " tente de retourner un objet...");
        objet.retourner();
    }
}