import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {
    private Personne p1;
    private Personne p2;

    @BeforeEach
    public void inti()throws SQLException{
        Personne.createTable();

        p1 = new Personne("Lepage", "Thomas");
        p2 = new Personne("Deflou", "Maxime");

        Personne.save(p1);
        Personne.save(p2);
    }

    @AfterEach
    public void after() throws SQLException{
        Personne.deleteTable();
    }

    @Test
    public void testSave()throws SQLException{
        Personne p3 = new Personne("Mathiot", "Theo");
        Personne.save(p3);

        assertNotEquals(-1, p3.getId());

        Personne personne = Personne.findById(p3.getId());
        assertEquals("Mathiot", personne.getNom());
        assertEquals("Theo", p3.getPrenom());
    }

    @Test
    public void testDelete()throws SQLException{
        Personne.delete(p1);

        assertEquals(-1, p1.getId());
        assertNull(Personne.findById(p1.getId()));
    }

}
