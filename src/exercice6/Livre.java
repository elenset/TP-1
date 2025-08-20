package exercice6;

public class Livre implements Empruntable {
    private String titre;
    private String auteur;
    private boolean estEmprunte;
    
    // Constructeur
    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
        this.estEmprunte = false;
    }
    
    // Getters et setters
    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getAuteur() {
        return auteur;
    }
    
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    
    public boolean isEstEmprunte() {
        return estEmprunte;
    }
    
    // Implémentation de l'interface Empruntable
    @Override
    public void emprunter() {
        if (!estEmprunte) {
            estEmprunte = true;
            System.out.println("Le livre '" + titre + "' de " + auteur + " a été emprunté avec succès.");
        } else {
            System.out.println("Le livre '" + titre + "' est déjà emprunté.");
        }
    }
    
    @Override
    public void retourner() {
        if (estEmprunte) {
            estEmprunte = false;
            System.out.println("Le livre '" + titre + "' de " + auteur + " a été retourné avec succès.");
        } else {
            System.out.println("Le livre '" + titre + "' n'était pas emprunté.");
        }
    }
    
    // Méthode toString pour afficher les informations du livre
    @Override
    public String toString() {
        return "Livre{" +
                "titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", estEmprunte=" + estEmprunte +
                '}';
    }
}