import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

public class TestFilm {
    Personne p1, p2;
    private Film f1, f2;

    @BeforeEach
    public void init()throws SQLException{
        Personne.createTable();
        Film.createTable();

        p1 = new Personne("Spielberg", "Steven");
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
    public void testSave() throws SQLException {
        assertNotEquals(-1, f1.getId());
        assertNotEquals(-1, f2.getId());

        assertNotNull(Film.findById(f1.getId()));
        assertNotNull(Film.findById(f2.getId()));
    }

    @Test
    public void testFindById() throws SQLException {
        Film film1 = Film.findById(f1.getId());
        Film film2 = Film.findById(f2.getId());

        assertNotNull(film1);
        assertNotNull(film2);

        assertEquals("Jurassic Park", film1.getTitre());
        assertEquals("Alien", film2.getTitre());
    }

    @Test
    public void testGetRealisateur() throws SQLException {
        Film film1 = Film.findById(f1.getId());
        Film film2 = Film.findById(f2.getId());

        assertEquals("Spielberg", film1.getRealisateur().getNom());
        assertEquals("Scott", film2.getRealisateur().getNom());

        assertEquals("Steven", film1.getRealisateur().getPrenom());
        assertEquals("Ridley", film2.getRealisateur().getPrenom());
    }

    @Test
    public void testDelete() throws SQLException {
        Film.delete(f1);

        assertEquals(-1, f1.getId());
        assertNull(Film.findById(f1.getId()));
        assertNotNull(Film.findById(f2.getId()));
    }


}
