package repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.Maladie;
import model.MaladieSymptome;
import model.Symptome;

public class MaladieRepository {
    public List<MaladieSymptome> findAllWithSymptomes(Connection conn) throws SQLException {
    String sql = """
        SELECT m.id AS maladie_id, m.titre, s.id AS symptome_id, s.libelle
        FROM maladie m
        LEFT JOIN maladie_symptome ms ON ms.id_maladie = m.id
        LEFT JOIN symptome s ON s.id = ms.id_symptome
        ORDER BY m.id, s.id
        """;
    Map<Integer, MaladieSymptome> parMaladie = new LinkedHashMap<>();
    try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            int idM = rs.getInt("maladie_id");
            MaladieSymptome ms = parMaladie.get(idM);
            if (ms == null) {
                ms = new MaladieSymptome(new Maladie(idM, rs.getString("titre")), new ArrayList<>());
                parMaladie.put(idM, ms);
            }
            int idS = rs.getInt("symptome_id");
            if (!rs.wasNull()) {
                ms.getSymptomes().add(new Symptome(idS, rs.getString("libelle")));
            }
        }
    }
    return new ArrayList<>(parMaladie.values());
}
}
