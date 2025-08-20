package exercice2;

public class Livre {
    private int ISBN;
    private String titre;
    private Auteur auteur;
    
    // Constructeur avec paramètres
    public Livre(int ISBN, String titre, Auteur auteur) {
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }
    
    // Getters
    public int getISBN() {
        return ISBN;
    }
    
    public String getTitre() {
        return titre;
    }
    
    public Auteur getAuteur() {
        return auteur;
    }
    
    // Méthode toString
    @Override
    public String toString() {
        return "ISBN: " + ISBN + ", Titre: " + titre + 
               "\nAuteur: " + auteur.toString();
    }
}