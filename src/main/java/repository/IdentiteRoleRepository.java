package repository;

import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import model.Genre;
import model.Identite;
import model.IdentiteRole;
import model.Patient;
import model.Roles;
import utils.Database;

/**
 * 
 * IdentiteRoleRepository
 */
@Repository
public class IdentiteRoleRepository {
    @Autowired
    private Database db;


    /**
     * Une méthode pour voir l'ensemble de tout le personnel qui ne sont pas dans la corbeille
     * @return
     */
    public List<IdentiteRole> findAllActive(){
        try (Connection conn = db.getConnection()) {
            return findAllActive(conn);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>(); 
        }
    }
    public List<IdentiteRole> findAllActive(Connection conn) throws SQLException{
        List<IdentiteRole> listeNotIntrash = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT ir.deleted_at,
               i.id AS identite_id, i.nom, i.prenom, i.age, i.adresse,
               r.id AS role_id, r.titre AS role_titre,
               g.id AS genre_id, g.titre AS genre_titre
            FROM identite_role ir
            JOIN identite i ON i.id = ir.id_identite
            JOIN roles r ON r.id = ir.id_role
            JOIN genre g ON g.id = i.id_genre
            WHERE 1 = 1 AND ir.deleted_at IS NULL
        """);
        try(Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql.toString());
        ) {
            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("deleted_at");
                LocalDateTime deletedAt = (ts == null) ? null : ts.toLocalDateTime();
                Genre g = new Genre(rs.getInt("genre_id"), rs.getString("genre_titre"));
                Roles role = new Roles(rs.getInt("role_id"), rs.getString("role_titre"));
                Identite i = new Identite(rs.getInt("identite_id"), rs.getString("nom"), rs.getString("prenom"), rs.getInt("age"), rs.getString("adresse"), g);
                IdentiteRole ir = new IdentiteRole(i, role, deletedAt);
                listeNotIntrash.add(ir);
            }
        } 
        return listeNotIntrash;
    }


    /**
     * insertion des identites et roles 
     * 0 insert auto pour éviter le problème 
     * @param idIdentite
     * @param idRoles
     */
    
    public void insertIdentiteRole(Connection conn , Integer idIdentite, Integer idRoles) throws SQLException{
        String sql = """
            INSERT INTO identite_role(id_identite,id_role) VALUES 
            (?,?) ON CONFLICT (id_identite, id_role) DO UPDATE SET deleted_at = NULL
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idIdentite);
            ps.setInt(2, idRoles);
            ps.executeUpdate();
            ps.close();
        }
    }

    
    /**
     * Insertion des identités
     * @param identite
     * @return
     */
    
    public Integer insertIdentite(Connection conn , Identite identite) throws SQLException{
        String sql = """
            INSERT INTO identite(nom,prenom,age,adresse,id_genre) VALUES (?,?,?,?,?) RETURNING id
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, identite.getNom());
            ps.setString(2, identite.getPrenom());
            ps.setInt(3, identite.getAge());
            ps.setString(4, identite.getAdresse());
            ps.setInt(5, identite.getGenre().getId());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt("id");
            }
        }
    }


    
    public Integer registerCompte(Connection conn , Identite identite, String login, String passwordHash) throws SQLException{
        String sql = """
            INSERT INTO compte(id_identite,login,password_hash) VALUES(?,?,?) RETURNING id_compte
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            Integer id_identite = insertIdentite(conn,identite);
            ps.setInt(1, id_identite);
            ps.setString(2, login);
            ps.setString(3, passwordHash);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt("id_compte");   
            }
        }
    }


    
    public Patient insert(Connection conn, int idIdentite) throws SQLException {
        String sql = "INSERT INTO patient(id_identite) VALUES (?) RETURNING id, code_patient";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idIdentite);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                Patient p = new Patient();
                p.setId(rs.getInt("id"));
                p.setCode_patient(rs.getString("code_patient"));
                return p;
            }
        }
    }


    public List<Roles> findActiveRolesByIdentite(Connection conn, int idIdentite) throws SQLException {
        String sql = """
            SELECT r.id, r.titre FROM identite_role ir JOIN roles r ON r.id = ir.id_role
            WHERE ir.id_identite = ? AND ir.deleted_at IS NULL
            """;
        List<Roles> roles = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idIdentite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) roles.add(new Roles(rs.getInt("id"), rs.getString("titre")));
            }
        }
        return roles;
    }

}
