package repository;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import model.IdentiteRole;
import model.Roles;
import utils.Database;

/**
 * 
 * IdentiteRoleRepository
 */
public class IdentiteRoleRepository {
    @Autowired
    private Database db;

    public List<Roles> findAllRoles(){
        try(Connection conn = db.getConnection()) {
            return findAllRoles(conn);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>(); 
        }
    }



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

    /**
     * puisque qu'une personne peux avoir plusieur rôle , on retourne une liste 
     * @param name
     * @param conn
     * @return
     * @throws SQLException
     */
    public List<IdentiteRole> findByName(String name, Connection conn) throws SQLException{
        
    }
}
