import activeRecord.Film;
import activeRecord.Personne;
import activeRecord.RealisateurAbsentException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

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

        p1.save();
        p2.save();

        f1 = new Film("Jurassic Park", p1);
        f2 = new Film("Alien", p2);

        f1.save();
        f2.save();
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
        f1.delete();

        assertEquals(-1, f1.getId());
        assertNull(Film.findById(f1.getId()));
        assertNotNull(Film.findById(f2.getId()));
    }

    @Test
    public void testFilmAvecPersonneInexistante() {

        Personne p3 = new Personne("Nolan", "Christopher");

        Film film = new Film("Inception", p3);

        assertThrows(RealisateurAbsentException.class, () -> {
            film.save();
        });

        assertEquals(-1, film.getId());
    }

}
