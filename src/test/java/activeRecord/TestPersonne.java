package activeRecord;

import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {
    @Test
    public void testFindAll() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        ArrayList<Personne> personnes = Personne.findAll();

        assertNotNull(personnes);
        assertEquals(4, personnes.size());
    }

    @Test
    public void testFindById() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Personne p = Personne.findById(1);

        assertNotNull(p);
        assertEquals(1, p.getId());
        assertEquals("Spielberg", p.getNom());
        assertEquals("Steven", p.getPrenom());
    }

    @Test
    public void testFindByIdInnexistant() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Personne p = Personne.findById(999);
        assertNull(p);
    }

    @Test
    public void testFindByName() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        ArrayList<Personne> personnes = Personne.findByName("Fincher");

        assertEquals(1, personnes.size());
        assertEquals("Fincher", personnes.get(0).getNom());
        assertEquals("David", personnes.get(0).getPrenom());
        assertEquals(4, personnes.get(0).getId());
    }

    @Test
    public void testFindByNameInnexistant() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        ArrayList<Personne> personnes = Personne.findByName("Inconnu");

        assertNotNull(personnes);
        assertTrue(personnes.isEmpty());
    }
}
