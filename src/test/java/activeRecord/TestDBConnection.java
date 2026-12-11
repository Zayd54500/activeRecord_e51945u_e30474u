package activeRecord;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Connection;
import java.sql.SQLException;

public class TestDBConnection {
    @Test
    public void testSingleton() throws SQLException, ClassNotFoundException {
        Connection c1 = DBConnection.getConnection();
        Connection c2 = DBConnection.getConnection();

        assertNotNull(c1);
        assertSame(c1,c2);
    }

    @Test
    public void testChangementDB() throws SQLException, ClassNotFoundException {
        DBConnection.setNomDB("testpersonne");
        Connection c1 = DBConnection.getConnection();
        DBConnection.setNomDB("testpersonne2");
        Connection c2 = DBConnection.getConnection();

        assertNotSame(c1, c2);
        assertTrue(c1.isClosed());
        assertEquals("testpersonne2", c2.getCatalog());

        DBConnection.setNomDB("testpersonne");
    }
}
