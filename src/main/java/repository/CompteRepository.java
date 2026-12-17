package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import model.Compte;
import utils.Database;

@Repository
public class CompteRepository {
    @Autowired 
    Database db;


    public Compte findByLogin(Connection conn, String login) throws SQLException {
        String sql = """
            SELECT c.id AS compte_id, c.login, c.password_hash, %s
            FROM compte c
            JOIN identite i ON i.id = c.id_identite
            JOIN genre g ON g.id = i.id_genre
            WHERE c.login = ?
            """.formatted(Mappers.identiteCols("i", "g", "i_"));
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Compte c = new Compte();
                c.setId_compte(rs.getInt("compte_id"));
                c.setLogin(rs.getString("login"));
                c.setPassword_hash(rs.getString("password_hash"));
                c.setId_identite(Mappers.identite(rs, "i_"));
                return c;
            }
        }
    }
}
