package activeRecord;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {
    @BeforeEach
    public void setUp() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Personne.deleteTable();
        Personne.createTable();
        Personne spielberg = new Personne("Spielberg", "Steven");
        Personne scott = new Personne("Scott", "Ridley");
        Personne kubrick = new Personne("Kubrick", "Stanley");
        Personne fincher = new Personne("Fincher", "David");
        spielberg.save(); scott.save(); kubrick.save(); fincher.save();
    }
    @AfterEach
    public void fin() throws SQLException, ClassNotFoundException{
        Personne.deleteTable();
    }
    @Test
    public void testFindAllPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        ArrayList<Personne> personnes = Personne.findAll();

        assertNotNull(personnes);
        assertEquals(4, personnes.size());
    }

    @Test
    public void testFindByIdPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Personne p = Personne.findById(1);

        assertNotNull(p);
        assertEquals(1, p.getId());
        assertEquals("Spielberg", p.getNom());
        assertEquals("Steven", p.getPrenom());
    }

    @Test
    public void testFindByIdInnexistantPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Personne p = Personne.findById(999);
        assertNull(p);
    }

    @Test
    public void testFindByNamePersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        ArrayList<Personne> personnes = Personne.findByName("Fincher");

        assertEquals(1, personnes.size());
        assertEquals("Fincher", personnes.get(0).getNom());
        assertEquals("David", personnes.get(0).getPrenom());
        assertEquals(4, personnes.get(0).getId());
    }

    @Test
    public void testFindByNameInnexistantPersonne() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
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
        Personne p = Personne.findById(3);
        p.delete();
        assertEquals(-1, p.getId());
        assertNull(Personne.findById(3));
        assertEquals(3, Personne.findAll().size());
    }

    @Test
    public void testDeletePersonneNonSauvee() throws Exception {
        Personne p = new Personne("Nolan", "Christopher");
        p.delete();
        assertEquals(-1, p.getId());
        assertEquals(4, Personne.findAll().size());
    }
}
