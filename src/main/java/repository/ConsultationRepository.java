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

import model.Consultation;
import model.Etablissement;
import model.Identite;
import model.Patient;
import model.Symptome;
import utils.Database;

@Repository
public class ConsultationRepository {
    @Autowired
    private Database db;

    private static final String BASE = """
        SELECT c.id AS consultation_id, c.date_consultation, c.temperature, c.poids, c.pouls,
               c.tension_systol, c.tension_diastol,
               e.id AS etab_id, e.nom AS etab_nom,
               p.id AS patient_id, p.code_patient, p.date_saisie,
               %s,
               %s
        FROM consultation c
        JOIN etablissement e ON e.id = c.id_etablissement
        JOIN patient p ON p.id = c.id_patient
        JOIN identite ip ON ip.id = p.id_identite
        JOIN genre gp ON gp.id = ip.id_genre
        JOIN identite im ON im.id = c.id_medecin
        JOIN genre gm ON gm.id = im.id_genre
        """.formatted(Mappers.identiteCols("ip", "gp", "p_"),
                      Mappers.identiteCols("im", "gm", "m_"));

    private Consultation map(ResultSet rs) throws SQLException {
        Timestamp ts = rs.getTimestamp("date_saisie");
        LocalDateTime date_saisie = (ts == null) ? null : ts.toLocalDateTime();
        Identite identite = Mappers.identite(rs, "i_");
        Patient p = new Patient(rs.getInt("patient_id"),rs.getString("code_patient"),identite,date_saisie);

        Identite medecin = Mappers.identite(rs, "m_");
        Etablissement e = new Etablissement(rs.getInt("etab_id"), rs.getString("etab_nom"));
        
        return new Consultation(rs.getInt("consultation_id"), p, medecin, e,
                Mappers.dateTime(rs, "date_consultation"),
                rs.getObject("temperature", Double.class), rs.getObject("poids", Double.class),
                rs.getObject("pouls", Integer.class),
                rs.getObject("tension_systol", Integer.class), rs.getObject("tension_diastol", Integer.class));
    }

    private List<Consultation> select(Connection conn, String where, int param) throws SQLException {
        String sql = BASE + where + " ORDER BY c.date_consultation DESC";
        List<Consultation> liste = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) liste.add(map(rs));
            }
        }
        return liste;
    }

    /** Pour le médecin : toutes les consultations d'un dossier patient. */
    public List<Consultation> findByPatient(Connection conn, int idPatient) throws SQLException {
        return select(conn, "WHERE c.id_patient = ?", idPatient);
    }

    /** Pour le patient connecté : on filtre sur SON identité, il ne peut donc pas lire celles d'un autre. */
    public List<Consultation> findByIdentitePatient(Connection conn, int idIdentite) throws SQLException {
        return select(conn, "WHERE p.id_identite = ?", idIdentite);
    }

    public Consultation findById(Connection conn, int idConsultation) throws SQLException {
        List<Consultation> l = select(conn, "WHERE c.id = ?", idConsultation);
        return l.isEmpty() ? null : l.get(0);
    }

    public List<Symptome> findSymptomes(Connection conn, int idConsultation) throws SQLException {
        String sql = """
            SELECT s.id, s.libelle
            FROM consultation_symptome cs JOIN symptome s ON s.id = cs.id_symptome
            WHERE cs.id_consultation = ? ORDER BY s.libelle
            """;
        List<Symptome> liste = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idConsultation);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) liste.add(new Symptome(rs.getInt("id"), rs.getString("libelle")));
            }
        }
        return liste;
    }
}
