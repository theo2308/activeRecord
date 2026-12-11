import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.sql.SQLException;

public class TestFilm {
    Personne p1, p2;

    @BeforeEach
    public void init(){
        try {
            this.p1 = new Personne("Steven", "Spielberg");
            this.p2 = new Personne("Ridley", "Scott");
            Personne.createTable();
            p1.save();
            p2.save();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @AfterEach
    public void clear(){
        try {
            Personne.deleteTable();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void testFilm(){

    }
}
