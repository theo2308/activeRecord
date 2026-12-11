import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class TestFilm {
    Personne p1, p2;
    private Film f1, f2;

    @BeforeEach
    public void init()throws SQLException{
        Personne.createTable();
        Film.createTable();

        p1 = new Personne("Sielberg", "Steven");
        p2 = new Personne("Scott", "Ridley");

        Personne.save(p1);
        Personne.save(p2);

        f1 = new Film("Jurassic Park", p1);
        f2 = new Film("Alien", p2);

        Film.save(f1);
        Film.save(f2);
    }

    @AfterEach
    public void clear()throws SQLException{
        Film.deleteTable();
        Personne.deleteTable();
    }

    @Test
    public void testFilm() throws SQLException {
        assertNotEquals(-1, p1.getId());
        assertNotEquals(-1, p2.getId());

        assertEquals(1, Personne.findByName("Spielberg").size());
        assertEquals(1, Personne.findByName("Scott").size());

        Film fi1 = Film.findById(f1.getId());
        Film fi2 = Film.findById(f2.getId());

        assertEquals("Jurassic Park", fi1.getTitre());
        assertEquals("Alien", fi2.getTitre());

        assertEquals("Spielberg", fi1.getRealisateur().getNom());
        assertEquals("Scott", fi2.getRealisateur().getNom());

        assertEquals("Steven", fi1.getRealisateur().getPrenom());
        assertEquals("Ridley", fi2.getRealisateur().getPrenom());
    }
}
