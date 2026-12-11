package activeRecord;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {
    @BeforeEach
    public void setUp() throws SQLException, ClassNotFoundException, RealisateurAbsentException {
        DBConnection.setNomDB("testpersonne2");

        Film.deleteTable();
        Personne.deleteTable();
        Personne.createTable();

        Personne spielberg = new Personne("Spielberg", "Steven");
        Personne scott = new Personne("Scott", "Ridley");
        Personne kubrick = new Personne("Kubrick", "Stanley");
        Personne fincher = new Personne("Fincher", "David");

        spielberg.save(); scott.save(); kubrick.save(); fincher.save();
        scott.save();
        kubrick.save();
        fincher.save();

        Film.createTable();

        new Film("Arche perdue", spielberg).save();
        new Film("Alien", scott).save();
        new Film("Temple Maudit", spielberg).save();
        new Film("Blade Runner", scott).save();
        new Film("Alien3", fincher).save();
        new Film("Fight Club", fincher).save();
        new Film("Orange Mecanique", kubrick).save();

    }
    @AfterEach
    public void fin() throws SQLException, ClassNotFoundException{
        Film.deleteTable();
        Personne.deleteTable();
        DBConnection.setNomDB("testpersonne");
    }
    @Test
    public void testFindAllPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne2");
        ArrayList<Personne> personnes = Personne.findAll();

        assertNotNull(personnes);
        assertEquals(4, personnes.size());
    }

    @Test
    public void testFindByIdPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne2");
        Personne p = Personne.findById(1);

        assertNotNull(p);
        assertEquals(1, p.getId());
        assertEquals("Spielberg", p.getNom());
        assertEquals("Steven", p.getPrenom());
    }

    @Test
    public void testFindByIdInnexistantPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne2");
        Personne p = Personne.findById(999);
        assertNull(p);
    }

    @Test
    public void testFindByNamePersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne2");
        ArrayList<Personne> personnes = Personne.findByName("Fincher");

        assertEquals(1, personnes.size());
        assertEquals("Fincher", personnes.get(0).getNom());
        assertEquals("David", personnes.get(0).getPrenom());
        assertEquals(4, personnes.get(0).getId());
    }

    @Test
    public void testFindByNameInnexistantPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne2");
        ArrayList<Personne> personnes = Personne.findByName("Inconnu");

        assertNotNull(personnes);
        assertTrue(personnes.isEmpty());
    }

    @Test
    public void testSaveNewPersonne() throws Exception {
        Personne p = new Personne("Nolan", "Christopher");
        assertEquals(-1, p.getId());
        p.save();
        assertEquals(5, p.getId());
        assertEquals(5, Personne.findAll().size());
        assertEquals("Nolan", Personne.findById(5).getNom());
    }

    @Test
    public void testSaveUpdatePersonne() throws Exception {
        Personne p = Personne.findById(2);
        p.setNom("Scott2");
        p.setPrenom("Ridley2");
        p.save();
        assertEquals(4, Personne.findAll().size());
        assertEquals("Scott2", Personne.findById(2).getNom());
        assertEquals("Ridley2", Personne.findById(2).getPrenom());
    }

    @Test
    public void testSaveDeuxFoisNeDuppliquePasPersonne() throws Exception {
        Personne p = new Personne("Nolan", "Christopher");
        p.save();
        p.save();
        assertEquals(5, Personne.findAll().size());
    }

    @Test
    public void testDeletePersonne() throws Exception {
        Personne p = new Personne("Nolan", "Christopher");
        p.save();

        int id = p.getId();
        p.delete();

        assertEquals(-1, p.getId());
        assertNull(Personne.findById(id));
        assertEquals(4, Personne.findAll().size());
    }

    @Test
    public void testDeletePersonneNonSauvee() throws Exception {
        Personne p = new Personne("Nolan", "Christopher");
        p.delete();
        assertEquals(-1, p.getId());
        assertEquals(4, Personne.findAll().size());
    }
    @Test
    public void testFindByIdFilm() throws Exception {
        Film f = Film.findById(1);
        assertEquals("Arche perdue", f.getTitre());
        assertEquals(1, f.getId_real());
    }

    @Test
    public void testFindByIdInexistantFilm() throws Exception {
        assertNull(Film.findById(999));
    }

    @Test
    public void testGetRealisateur() throws Exception {
        Personne r = Film.findById(2).getRealisateur();
        assertEquals("Scott", r.getNom());
    }

    @Test
    public void testFindByRealisateur() throws Exception {
        ArrayList<Film> films = Film.findByRealisateur(Personne.findById(1));
        assertEquals(2, films.size());
        assertEquals("Arche perdue", films.get(0).getTitre());
        assertEquals("Temple Maudit", films.get(1).getTitre());
    }

    @Test
    public void testFindByRealisateurNonSauve() throws Exception {
        assertTrue(Film.findByRealisateur(new Personne("Nolan", "Christopher")).isEmpty());
    }

    @Test
    public void testSaveNewFilm() throws Exception {
        Film f = new Film("Les Dents de la mer", Personne.findById(1));
        f.save();
        assertEquals(8, f.getId());
        assertEquals("Les Dents de la mer", Film.findById(8).getTitre());
    }

    @Test
    public void testSaveUpdateFilm() throws Exception {
        Film f = Film.findById(5);
        f.setTitre("Alien 3");
        f.setRealisateur(Personne.findById(2));
        f.save();
        assertEquals("Alien 3", Film.findById(5).getTitre());
        assertEquals(2, Film.findById(5).getId_real());
    }

    // 12.2 / 12.4 : réalisateur construit hors de la base
    @Test
    public void testSaveRealisateurAbsent() {
        Film f = new Film("Inception", new Personne("Nolan", "Christopher"));
        assertThrows(RealisateurAbsentException.class, f::save);
        assertEquals(-1, f.getId());
    }

    @Test
    public void testSaveApresSauvegardeDuRealisateur() throws Exception {
        Personne nolan = new Personne("Nolan", "Christopher");
        nolan.save();
        Film f = new Film("Inception", nolan);
        f.save();
        assertNotEquals(-1, f.getId());
    }

    @Test
    public void testUpdateRealisateurAbsent() throws Exception {
        Film f = Film.findById(1);
        f.setRealisateur(new Personne("Nolan", "Christopher"));
        assertThrows(RealisateurAbsentException.class, f::save);
    }

    @Test
    public void testSaveRealisateurSupprimeDepuis() throws Exception {
        Personne nolan = new Personne("Nolan", "Christopher");
        nolan.save();
        Film f = new Film("Inception", nolan);
        nolan.delete();
        assertThrows(RealisateurAbsentException.class, f::save);
    }

    @Test
    public void testDeleteFilm() throws Exception {
        Film f = Film.findById(7);
        f.delete();
        assertEquals(-1, f.getId());
        assertNull(Film.findById(7));
    }

    @Test
    public void testDeleteRealisateurAvecFilmsInterdit() throws Exception {
        assertThrows(SQLException.class, () -> Personne.findById(1).delete());
    }
}
