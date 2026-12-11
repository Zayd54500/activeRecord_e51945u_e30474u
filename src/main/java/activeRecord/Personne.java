package activeRecord;

public class Personne {
    private int id;
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom) {
        this.id = -1;
        this.prenom = prenom;
        this.nom = nom;
    }

    public int getId() {
        return this.id;
    }

    public String getPrenom() {
        return this.getPrenom();
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return this.prenom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "(" +  this.id + ") " + this.nom + ", " + this.prenom;
    }
}
