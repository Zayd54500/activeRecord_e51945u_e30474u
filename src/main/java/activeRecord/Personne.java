package activeRecord;

import java.sql.*;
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
        return "(" + this.id + ") " + this.nom + ", " + this.prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException, ClassNotFoundException {
        ArrayList<Personne> personnes = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        String SQLPrep = "SELECT * FROM personne";
        PreparedStatement prep = connect.prepareStatement(SQLPrep);

        prep.execute();
        ResultSet rs = prep.getResultSet();

        while (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");

            Personne p = new Personne(nom, prenom);
            p.id = id;

            personnes.add(p);
        }
        rs.close();
        prep.close();
        return personnes;
    }

    public static Personne findById(int id) throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "SELECT * FROM personne WHERE id=?;";
        PreparedStatement prep = connect.prepareStatement(SQLprep);

        prep.setInt(1, id);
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

        prep.setString(1, nom);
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
    public static void createTable() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "CREATE TABLE personne ("
                + "id INT NOT NULL AUTO_INCREMENT, "
                + "nom VARCHAR(40) NOT NULL, "
                + "prenom VARCHAR(40) NOT NULL, "
                + "PRIMARY KEY (id))";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.execute();
        prep.close();
    }

    public static void deleteTable() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "DROP TABLE IF EXISTS personne";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.execute();
        prep.close();
    }

    public void delete() throws SQLException, ClassNotFoundException {
        if (this.id == -1) {
            return;
        }
        Connection connect = DBConnection.getConnection();
        String SQLprep = "DELETE FROM personne WHERE id=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setInt(1, this.id);
        prep.executeUpdate();
        prep.close();
        this.id = -1;
    }

    public void save() throws SQLException, ClassNotFoundException {
        if (this.id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "INSERT INTO personne (nom, prenom) VALUES (?, ?)";
        PreparedStatement prep = connect.prepareStatement(SQLprep, Statement.RETURN_GENERATED_KEYS);
        prep.setString(1, this.nom);
        prep.setString(2, this.prenom);
        prep.executeUpdate();

        ResultSet rs = prep.getGeneratedKeys();
        if (rs.next()) {
            this.id = rs.getInt(1);
        }
        rs.close();
        prep.close();
    }

    private void update() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "UPDATE personne SET nom=?, prenom=? WHERE id=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setString(1, this.nom);
        prep.setString(2, this.prenom);
        prep.setInt(3, this.id);
        prep.executeUpdate();
        prep.close();
    }
}
