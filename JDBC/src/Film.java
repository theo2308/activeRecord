import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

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

    public int getId(){
        return this.id;
    }

    public String getTitre(){
        return this.titre;
    }

    public int getIdReal(){
        return this.id_real;
    }

    public void setId(int id){
        this.id = id;
    }
    public static void createTable() throws SQLException {
        String crt = "CREATE TABLE Film ( "
                + "ID INTEGER AUTO_INCREMENT,"
                + "TITRE varchar(40) NOT NULL, "
                + "ID_REAL INTEGER DEFAULT NULL, "
                + "PRIMARY KEY (ID))";
        Statement stmt = DBConnection.getConnection().createStatement();
        stmt.executeUpdate(crt);
    }

    public static void deleteTable() throws SQLException{
        String dlt = "DROP TABLE Film";
        Statement stmt = DBConnection.getConnection().createStatement();
        stmt.executeUpdate(dlt);
    }

    public static Film findById(int id) throws SQLException {
        String rq = "SELECT titre, ID_REAL FROM Film WHERE ID = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(rq);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Film f = null;
        if (rs.next()) {
            f = new Film(id, rs.getInt("ID_REAL"), rs.getString("titre"));
        }

        return f;
    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(this.id_real);
    }

    public static void delete(Film f) throws SQLException {
        String rq = "DELETE FROM Film WHERE id = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(rq);
        ps.setInt(1, f.getId());
        ps.executeUpdate();
        f.setId(-1);
    }

    public static void save(Film f) throws SQLException, RealisateurAbsentException{

        if (f.getId() == -1){
            f.saveNew(f);
        } else {
            f.update(f);
        }
    }

    private void saveNew(Film f) throws SQLException{
        String sv = "INSERT INTO Film (titre, id_real) VALUES (?, ?)";

        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sv, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, f.getTitre());
        ps.setInt(2, f.getIdReal());
        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        int autoInc = -1;
        if (rs.next()) {
            autoInc = rs.getInt(1);
        }
        f.setId(autoInc);
    }

    public void update(Film f) throws SQLException{
        String sv = "UPDATE Film SET titre = ? AND id_real = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sv);
        ps.setString(1, f.getTitre());
        ps.setInt(2, f.getIdReal());
        ps.setInt(3, f.getId());
        ps.executeUpdate();
    }


    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException{
        int id_real = p.getId();
        String rq = "SELECT * from Film WHERE id_real = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(rq);
        ps.setInt(1, id_real);
        ResultSet rs = ps.executeQuery();
        Film f;
        ArrayList<Film> liste = new ArrayList<>();
        while (rs.next()){
            f = new Film(rs.getInt("id"), id_real, rs.getString("titre"));
            liste.add(f);
        }
        return liste;

    }
}