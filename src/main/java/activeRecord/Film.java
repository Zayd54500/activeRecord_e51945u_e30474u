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
}