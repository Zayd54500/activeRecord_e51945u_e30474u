package activeRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "(" +  this.id + ") " + this.nom + ", " + this.prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        String SQLPrep = "SELECT * FROM personne";
        PreparedStatement prep = connect.prepareStatement(SQLPrep);

        prep.execute();
        ResultSet rs = prep.getResultSet();

        while(rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");

            Personne p = new Personne(nom, prenom);
            p.id = id;

            personnes.add(p);
        }
        rs.close();
        prep.close();
        return  personnes;
    }

    public static Personne findById(int id) throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "SELECT * FROM personne WHERE id=?;";
        PreparedStatement prep = connect.prepareStatement(SQLprep);

        prep.setInt(1,id);
        prep.execute();

        ResultSet rs = prep.getResultSet();
        Personne p = null;

        if (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            p = new Personne(nom, prenom);
            p.id = rs.getInt("id");
        }
        rs.close();
        prep.close();
        return p;
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect = DBConnection.getConnection();

        String SQLprep = "SELECT * FROM personne WHERE nom=?;";
        PreparedStatement prep = connect.prepareStatement(SQLprep);

        prep.setString(1,nom);
        prep.execute();

        ResultSet rs = prep.getResultSet();

        while (rs.next()) {
            String prenom = rs.getString("prenom");
            Personne p = new Personne(rs.getString("nom"), prenom);
            p.id = rs.getInt("id");
            personnes.add(p);
        }
        rs.close();
        prep.close();
        return personnes;
    }
}
