package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLDataException;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import model.Etablissement;
import model.Genre;
import model.Maladie;
import model.Medicament;
import model.Roles;
import model.Symptome;
import utils.Database;

@Repository
public class SampleRepository {
    @Autowired
    private Database db;

    /**
     * fonction retournant tout les rôles
     * @return
     */
    public List<Roles> findAllRoles(Connection conn) throws SQLException{
        List<Roles> listeRoles = new ArrayList<>();
        String sql = "SELECT * FROM roles";
        try (
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
        ) {
            while (rs.next()) {
                Roles role = new Roles(rs.getInt("id"), rs.getString("titre"));
                listeRoles.add(role);
            }
        } catch (SQLException e) {
            e.getErrorCode();
            e.getClass();
            e.getLocalizedMessage();
            e.printStackTrace();
        }
        return listeRoles;
    }

    public Integer findRoleByTitle(Connection conn , String title) throws SQLException{
        String sql = """
            SELECT * FROM roles WHERE titre ILIKE ?
        """;
        String like = "%" + title + "%";
        Integer idRoles = 0 ;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) idRoles = rs.getInt("id");
            }
        }
        return idRoles;
    }


    public List<Genre> findGender(Connection conn) throws SQLException {
        List<Genre> listeGenre = new ArrayList<>();
        String sql = """
            SELECT * FROM genre;
        """;
        try (Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
        ) {
            while (rs.next()) {
                Genre g = new Genre(rs.getInt("id"), rs.getString("titre"));
                listeGenre.add(g);
            }   
        }
        return listeGenre;
    }


    public  List<Etablissement> allEtablishment(Connection conn) throws SQLException{
        String sql ="""
            SELECT * FROM etablissement
        """;
        List<Etablissement> liste= new ArrayList<>();
        try (Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
        ) {
            while (rs.next()) {
                Etablissement e = new Etablissement(rs.getInt("id"), rs.getString("nom"));
                liste.add(e);
            }
        }
        return liste;
    }


    public List<Symptome> findAllSymptomes(Connection conn) throws SQLException {
        List<Symptome> l = new ArrayList<>();
        try (Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, libelle FROM symptome ORDER BY libelle")) {
            while (rs.next()) l.add(new Symptome(rs.getInt("id"), rs.getString("libelle")));
        }
        return l;
    }

   
    public List<Maladie> findAllMaladies(Connection conn) throws SQLException {
        List<Maladie> l = new ArrayList<>();
        try (Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, titre FROM maladie ORDER BY titre")) {
            while (rs.next()) l.add(new Maladie(rs.getInt("id"), rs.getString("titre")));
        }
        return l;
    }


    public List<Medicament> findAllMedicaments(Connection conn) throws SQLException {
        List<Medicament> l = new ArrayList<>();
        try (Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, nom FROM medicament ORDER BY nom")) {
            while (rs.next()) l.add(new Medicament(rs.getInt("id"), rs.getString("nom")));
        }
        return l;
    }
}
