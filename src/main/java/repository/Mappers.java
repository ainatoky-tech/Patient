package repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import model.Genre;
import model.Identite;

final class Mappers {
    private Mappers(){}

    static String identiteCols(String i,String g,String p) {
        return i + ".id AS " + p + "id, " + i + ".nom AS " + p + "nom, "
             + i + ".prenom AS " + p + "prenom, " + i + ".age AS " + p + "age, "
             + i + ".adresse AS " + p + "adresse, "
             + g + ".id AS " + p + "genre_id, " + g + ".titre AS " + p + "genre_titre";
    }

    static Identite identite(ResultSet rs, String p) throws SQLException {
        Genre g = new Genre(rs.getInt(p + "genre_id"), rs.getString(p + "genre_titre"));
        return new Identite(rs.getInt(p + "id"), rs.getString(p + "nom"), rs.getString(p + "prenom"),
                rs.getInt(p + "age"), rs.getString(p + "adresse"), g);
    }

    static LocalDateTime dateTime(ResultSet rs, String col) throws SQLException {
        Timestamp ts = rs.getTimestamp(col);
        return ts == null ? null : ts.toLocalDateTime();
    }

}
