package activeRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Film {
    private String titre;
    private int id;
    private int id_real;

    public Film(String t, Personne p) {
        this.titre = t;
        this.id = -1;
        this.id_real = p.getId();
    }

    private Film(String t, int i, int iR) {
        this.titre = t;
        this.id = i;
        this.id_real = iR;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getId_real() {
        return id_real;
    }

    public void setRealisateur(Personne p) {
        this.id_real = p.getId();
    }

    public static Film findById(int id) throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "SELECT * FROM film WHERE id=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setInt(1, id);
        ResultSet rs = prep.executeQuery();
        Film f = null;
        if (rs.next()) {
            f = new Film(rs.getString("titre"), rs.getInt("id"), rs.getInt("id_rea"));
        }
        rs.close();
        prep.close();
        return f;
    }

    public Personne getRealisateur() throws SQLException, ClassNotFoundException {
        return Personne.findById(this.id_real);
    }

    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException, ClassNotFoundException {
        ArrayList<Film> films = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        String SQLprep = "SELECT * FROM film WHERE id_rea=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setInt(1, p.getId());
        ResultSet rs = prep.executeQuery();
        while (rs.next()) {
            films.add(new Film(rs.getString("titre"), rs.getInt("id"), rs.getInt("id_rea")));
        }
        rs.close();
        prep.close();
        return films;
    }
    public static void createTable() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "CREATE TABLE film ("
                + "id INT NOT NULL AUTO_INCREMENT, "
                + "titre VARCHAR(40) NOT NULL, "
                + "id_rea INT DEFAULT NULL, "
                + "PRIMARY KEY (id), "
                + "KEY id_rea (id_rea), "
                + "CONSTRAINT film_ibfk_1 FOREIGN KEY (id_rea) REFERENCES personne (id))";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.execute();
        prep.close();
    }

    public static void deleteTable() throws SQLException, ClassNotFoundException {
        Connection connect = DBConnection.getConnection();
        String SQLprep = "DROP TABLE IF EXISTS film";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.execute();
        prep.close();
    }

    public void delete() throws SQLException, ClassNotFoundException {
        if (this.id == -1) {
            return;
        }
        Connection connect = DBConnection.getConnection();
        String SQLprep = "DELETE FROM film WHERE id=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setInt(1, this.id);
        prep.executeUpdate();
        prep.close();
        this.id = -1;
    }

    public void save() throws SQLException, ClassNotFoundException, RealisateurAbsentException {
        if (this.id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void verifierRealisateur() throws SQLException, ClassNotFoundException, RealisateurAbsentException {
        if (this.id_real == -1 || Personne.findById(this.id_real) == null) {
            throw new RealisateurAbsentException();
        }
    }

    private void saveNew() throws SQLException, ClassNotFoundException, RealisateurAbsentException {
        verifierRealisateur();
        Connection connect = DBConnection.getConnection();
        String SQLprep = "INSERT INTO film (titre, id_rea) VALUES (?, ?)";
        PreparedStatement prep = connect.prepareStatement(SQLprep, Statement.RETURN_GENERATED_KEYS);
        prep.setString(1, this.titre);
        prep.setInt(2, this.id_real);
        prep.executeUpdate();

        ResultSet rs = prep.getGeneratedKeys();
        if (rs.next()) {
            this.id = rs.getInt(1);
        }
        rs.close();
        prep.close();
    }

    private void update() throws SQLException, ClassNotFoundException, RealisateurAbsentException {
        verifierRealisateur();
        Connection connect = DBConnection.getConnection();
        String SQLprep = "UPDATE film SET titre=?, id_rea=? WHERE id=?";
        PreparedStatement prep = connect.prepareStatement(SQLprep);
        prep.setString(1, this.titre);
        prep.setInt(2, this.id_real);
        prep.setInt(3, this.id);
        prep.executeUpdate();
        prep.close();
    }

}