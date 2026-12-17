package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import model.Identite;
import model.Patient;
import utils.Database;

@Repository
public class PatientRepository {
    @Autowired
    private Database db;

    /**
     * une requête généralisé avec les joins nécéssaire
     */
    private static final String BASE = """
        SELECT p.id AS patient_id, p.code_patient, p.date_saisie, %s
        FROM patient p
        JOIN identite i ON i.id = p.id_identite
        JOIN genre g ON g.id = i.id_genre
        """.formatted(Mappers.identiteCols("i", "g", "i_"));

    private Patient map(ResultSet rs) throws SQLException {
        LocalDateTime date_saisie = Mappers.dateTime(rs, "date_saisie");

        Identite identite = Mappers.identite(rs, "i_");
        return new Patient(rs.getInt("patient_id"), rs.getString("code_patient"),
                identite, date_saisie);
    }

    public Patient findByCode(Connection conn, String code) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(BASE + " WHERE p.code_patient = ?")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /** Option A : les patients avec qui ce médecin a déjà fait une consultation. */
    public List<Patient> findByMedecin(Connection conn, int idMedecin) throws SQLException {
        String sql = BASE + """
            WHERE EXISTS (SELECT 1 FROM consultation c WHERE c.id_patient = p.id AND c.id_medecin = ?)
            ORDER BY i.nom, i.prenom
            """;
        List<Patient> liste = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMedecin);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) liste.add(map(rs));
            }
        }
        return liste;
    }

    /** Recherche pour le formulaire de consultation (n'importe quel patient). */
    /**
     * recherche par mot clé
     * @param q
     * @return
     */

    public List<Patient> search(Connection conn, String q) throws SQLException {
        String sql = BASE + """
            WHERE i.nom ILIKE ? OR i.prenom ILIKE ? OR p.code_patient ILIKE ?
            ORDER BY i.nom, i.prenom LIMIT 50
            """;
        String like = "%" + q + "%";
        List<Patient> liste = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) liste.add(map(rs));
            }
        }
        return liste;
    }
}
