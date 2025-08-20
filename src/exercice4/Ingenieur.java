package exercice4;

public class Ingenieur extends Employe {
    private String specialite;
    
    // Constructeur sans paramètres
    public Ingenieur() {
        super();
        this.specialite = "";
    }
    
    // Constructeur avec paramètres
    public Ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }
    
    // Getter et setter pour spécialité
    public String getSpecialite() {
        return specialite;
    }
    
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    
    // Redéfinition de la méthode calculerSalaire avec augmentation de 15%
    @Override
    public double calculerSalaire() {
        return salaire * 1.15;
    }
    
    // Redéfinition de la méthode afficherInformations
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Spécialité: " + specialite);
    }
}