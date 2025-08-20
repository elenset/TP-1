package exercice4;

public abstract class Employe {
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;
    protected double salaire;
    
    // Constructeur sans paramètres
    public Employe() {
        this.nom = "";
        this.prenom = "";
        this.email = "";
        this.telephone = "";
        this.salaire = 0.0;
    }
    
    // Constructeur avec paramètres
    public Employe(String nom, String prenom, String email, String telephone, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }
    
    // Getters et setters
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public double getSalaire() {
        return salaire;
    }
    
    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }
    
    // Méthode abstraite pour calculer le salaire
    public abstract double calculerSalaire();
    
    // Méthode pour afficher les informations de base
    public void afficherInformations() {
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Email: " + email);
        System.out.println("Téléphone: " + telephone);
        System.out.println("Salaire de base: " + salaire + " DH");
        System.out.println("Salaire calculé: " + calculerSalaire() + " DH");
    }
}