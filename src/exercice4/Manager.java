package exercice4;

public class Manager extends Employe {
    private String service;
    
    // Constructeur sans paramètres
    public Manager() {
        super();
        this.service = "";
    }
    
    // Constructeur avec paramètres
    public Manager(String nom, String prenom, String email, String telephone, double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }
    
    // Getter et setter pour service
    public String getService() {
        return service;
    }
    
    public void setService(String service) {
        this.service = service;
    }
    
    // Redéfinition de la méthode calculerSalaire avec augmentation de 20%
    @Override
    public double calculerSalaire() {
        return salaire * 1.20;
    }
    
    // Redéfinition de la méthode afficherInformations
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Service: " + service);
    }
}