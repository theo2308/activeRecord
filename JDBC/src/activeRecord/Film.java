package activeRecord;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Film {

    private String titre;
    private int id, id_rea;

    public Film(String t, Personne p){
        this.titre = t;
        this.id = -1;
        this.id_rea = p.getId();
    }

    private Film(int id, int id_r, String t){
        this.id = id;
        this.id_rea = id_r;
        this.titre = t;
    }

    public int getId(){
        return this.id;
    }

    public String getTitre(){
        return this.titre;
    }

    public int getIdReal(){
        return this.id_rea;
    }

    public void setId(int id){
        this.id = id;
    }
    public static void createTable() throws SQLException {
        String crt = "CREATE TABLE Film ( "
                + "ID INTEGER AUTO_INCREMENT NOT NULL, "
                + "TITRE varchar(40) NOT NULL, "
                + "ID_REA INTEGER DEFAULT NULL, "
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
        return Personne.findById(this.id_rea);
    }

    public void delete() throws SQLException {
        String del = "DELETE FROM Film WHERE id = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(del);
        ps.setInt(1, this.id);
        ps.executeUpdate();
        this.id = -1;
    }

    public void save() throws SQLException, RealisateurAbsentException {
        if (Personne.findById(this.id_rea) == null) {
            throw new RealisateurAbsentException("Erreur");
        }
        if (this.id == -1) {
            this.saveNew();
        } else {
            this.update();
        }
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setIdRea(int id_rea) {
        this.id_rea = id_rea;
    }

    private void saveNew() throws SQLException{
        String sv = "INSERT INTO Film (titre, id_rea) VALUES (?, ?)";

        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sv, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, this.titre);
        ps.setInt(2, this.id_rea);
        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        int autoInc = -1;
        if (rs.next()) {
            autoInc = rs.getInt(1);
        }
        this.id = autoInc;
    }

    public void update() throws SQLException{
        String sv = "UPDATE Film SET titre = ?, id_rea = ? WHERE id = ? ";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sv);
        ps.setString(1, this.titre);
        ps.setInt(2, this.id_rea);
        ps.setInt(3, this.id);
        ps.executeUpdate();
    }


    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException{
        int id_rea = p.getId();
        String rq = "SELECT * from Film WHERE id_rea = ?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(rq);
        ps.setInt(1, id_rea);
        ResultSet rs = ps.executeQuery();
        Film f;
        ArrayList<Film> liste = new ArrayList<>();
        while (rs.next()){
            f = new Film(rs.getInt("id"), id_rea, rs.getString("titre"));
            liste.add(f);
        }
        return liste;

    }
}
