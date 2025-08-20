package exercice2;

public class Adherent extends Personne {
    private int numAdherent;
    
    // Constructeur avec paramètres
    public Adherent(String nom, String prenom, String email, String tel, int age, int numAdherent) {
        super(nom, prenom, email, tel, age);
        this.numAdherent = numAdherent;
    }
    
    // Getter pour numAdherent
    public int getNumAdherent() {
        return numAdherent;
    }
    
    // Redéfinition de la méthode toString
    @Override
    public String toString() {
        return super.toString() + ", Numéro Adhérent: " + numAdherent;
    }
}