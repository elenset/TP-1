package exercice6;

public class DVD implements Empruntable {
    private String titre;
    private String realisateur;
    private boolean estEmprunte;
    
    // Constructeur
    public DVD(String titre, String realisateur) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.estEmprunte = false;
    }
    
    // Getters et setters
    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getRealisateur() {
        return realisateur;
    }
    
    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }
    
    public boolean isEstEmprunte() {
        return estEmprunte;
    }
    
    // Implémentation de l'interface Empruntable
    @Override
    public void emprunter() {
        if (!estEmprunte) {
            estEmprunte = true;
            System.out.println("Le DVD '" + titre + "' réalisé par " + realisateur + " a été emprunté avec succès.");
        } else {
            System.out.println("Le DVD '" + titre + "' est déjà emprunté.");
        }
    }
    
    @Override
    public void retourner() {
        if (estEmprunte) {
            estEmprunte = false;
            System.out.println("Le DVD '" + titre + "' réalisé par " + realisateur + " a été retourné avec succès.");
        } else {
            System.out.println("Le DVD '" + titre + "' n'était pas emprunté.");
        }
    }
    
    // Méthode toString pour afficher les informations du DVD
    @Override
    public String toString() {
        return "DVD{" +
                "titre='" + titre + '\'' +
                ", realisateur='" + realisateur + '\'' +
                ", estEmprunte=" + estEmprunte +
                '}';
    }
}