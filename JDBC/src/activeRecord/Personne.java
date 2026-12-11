package activeRecord;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Personne {
    private int id;
    private String nom;
    private String prenom;

    public Personne(String n, String p){
        this.nom = n;
        this.prenom = p;
        this.id = -1;
    }

    public void setId(int id){
        if (id >= -1) {
            this.id = id;
        }
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getId(){
        return this.id;
    }

    public String getNom(){
        return this.nom;
    }

    public String getPrenom(){
        return this.prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        ArrayList<Personne> personne = new ArrayList<>();
        String rq = "SELECT * FROM Personne";
        Statement stmt = DBConnection.getConnection().createStatement();
        ResultSet rs = stmt.executeQuery(rq);
        Personne p;
        while(rs.next()){
            p = new Personne(rs.getString("nom"),rs.getString("prenom"));
            p.setId(rs.getInt("id"));
            personne.add(p);
        }
        return personne;
    }

    public static Personne findById(int id) throws SQLException{
        String rq = "SELECT * FROM Personne WHERE id = ?";
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(rq);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Personne p = null;
        while (rs.next()){
            p = new Personne(rs.getString("nom"),rs.getString("prenom"));
            p.setId(id);
        }
        return p;
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException{
        String rq = "SELECT * FROM Personne WHERE nom = ?";
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(rq);
        stmt.setString(1, nom);
        ResultSet rs = stmt.executeQuery();
        ArrayList<Personne> personne = new ArrayList<>();
        Personne p;
        while (rs.next()){
            p = new Personne(rs.getString("nom"),rs.getString("prenom"));
            p.setId(rs.getInt("id"));
            personne.add(p);
        }
        return personne;
    }

    public static void createTable() throws SQLException {
        String crt = "CREATE TABLE Personne ( "
                + "ID INTEGER AUTO_INCREMENT NOT NULL, " + "NOM varchar(40) NOT NULL, "
                + "PRENOM varchar(40) NOT NULL, " + "PRIMARY KEY (ID))";
        Statement stmt = DBConnection.getConnection().createStatement();
        stmt.executeUpdate(crt);
    }

    public static void deleteTable() throws SQLException{
        String dlt = "DROP TABLE Personne";
        Statement stmt = DBConnection.getConnection().createStatement();
        stmt.executeUpdate(dlt);
    }

    public void delete() throws SQLException {
        String rq = "DELETE FROM Personne WHERE id = ?";
        PreparedStatement smt = DBConnection.getConnection().prepareStatement(rq);
        smt.setInt(1, this.id);
        smt.executeUpdate();
        this.id=-1;
    }

    public void save() throws SQLException {
        if (this.id == -1){
            this.saveNew();
        } else {
            this.update();
        }

    }

    private void saveNew() throws SQLException{
        String rq = "INSERT INTO Personne (nom, prenom) VALUES (?, ?)";
        PreparedStatement prep = DBConnection.getConnection().prepareStatement(rq, Statement.RETURN_GENERATED_KEYS);
        prep.setString(1, this.nom);
        prep.setString(2, this.prenom);
        prep.executeUpdate();
        ResultSet rs = prep.getGeneratedKeys();
        int autoInc = -1;
        if (rs.next()) {
            autoInc = rs.getInt(1);
        }
        this.id = autoInc;
    }

    public void update() throws SQLException{
        String rq = "UPDATE Personne SET nom = ?, prenom = ? WHERE id = ? ";
        PreparedStatement smt = DBConnection.getConnection().prepareStatement(rq);
        smt.setString(1, this.nom);
        smt.setString(2, this.prenom);
        smt.setInt(3, this.id);
        smt.executeUpdate();
    }
}
