import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Film {

    private String titre;
    private int id, id_real;

    public Film(String t, Personne p){
        this.titre = t;
        this.id = -1;
        this.id_real = p.getId();
    }

    private Film(int id, int id_r, String t){
        this.id = id;
        this.id_real = id_r;
        this.titre = t;
    }
    public static Film findById(int id) throws SQLException {
        String rq = "SELECT titre, id_rea FROM Film " +
                    "WHERE id = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(rq);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Film f = null;
        if (rs.next()){
            f = new Film(id, rs.getInt("id_rea"), rs.getString("titre"));
        }
        return f;
    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(this.id_real);
    }
}
