import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class TestFilm {
    Personne p1, p2;

    @BeforeEach
    public void init(){
        try {
            this.p1 = new Personne("Steven", "Spielberg");
            this.p2 = new Personne("Ridley", "Scott");
            Personne.createTable();
            Personne.save(p1);
            Personne.save(p2);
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
