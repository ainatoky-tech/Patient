package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Compte;
import model.Identite;
import model.IdentiteRole;
import model.Roles;
import repository.CompteRepository;
import repository.IdentiteRoleRepository;
import repository.SampleRepository;
import utils.Database;

@Service
public class AuthService {
    @Autowired private Database db;
    @Autowired private CompteRepository compteRepo;
    @Autowired private Identite identite;
    @Autowired private IdentiteRole identiteRole;
    @Autowired private IdentiteRoleRepository identiteRoleRepo;
    @Autowired private SampleRepository sampleRepo;

    

    /**
     * lister les comptes selon le login et le password
     * si le password correspond on envoie on prend l'id du compte et son identité
     * on prend le rôle correspondant à l'identité 
     * @param login
     * @param Password
     * @return
     * @throws Exception
     */
    public IdentiteRole login (String login, String Password) throws Exception {
        try(Connection conn = db.getConnection()){
            Compte c = compteRepo.findByLogin(conn,login);
            Boolean passwordOK = BCrypt.checkpw(Password, c.getPassword_hash());
            if(c == null || !passwordOK){
                return null;
            }
            Identite i = c.getId_identite();
            List<Roles> roles = identiteRoleRepo.findActiveRolesByIdentite(conn,i.getId());
            if(roles.isEmpty()) return null; // le compte est dans la corbeille donc aucune connection possible 

            identiteRole.setRoles(roles.get(0));
            IdentiteRole ir = new IdentiteRole(i, roles.get(0), null);
            return ir;
        }
    }

    /**
     * catch des exceptions sql (cas de base non trouvée)
     * @param e
     * @return
     */
    private Exception traduire(SQLException e) {
        if ("23505".equals(e.getSQLState()) && e.getMessage().contains("compte_login_key")) {
            return new IllegalStateException("Ce login est déjà utilisé");
        }
        return e;
    }

    /**
     * vérifier si quelque champs sont vides
     * @param s
     * @return
     */
    private boolean vide(String s) {
        return s == null || s.isBlank();
    }

    /**
     * check de sécurité concernant le remplissage de champs 
     * @param i
     * @param login
     * @param password
     */
    private void checkValidite(Identite i , String login, String password){
        if (i == null || vide(i.getNom()) || vide(i.getPrenom()))
            throw new IllegalArgumentException("Le nom et le prénom sont obligatoires");
        if (i.getAge() == null || i.getAge() < 0 || i.getAge() > 130)
            throw new IllegalArgumentException("Âge invalide");
        if (i.getGenre() == null || i.getGenre().getId() == null)
            throw new IllegalArgumentException("Le genre est obligatoire");
        if (vide(login))
            throw new IllegalArgumentException("Le login est obligatoire");
        if (password == null || password.length() < 8)
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 8 caractères");
    }

    public Integer newPersonnel(Identite identite,String login,String password,String roles){
        if(!"medecin".equalsIgnoreCase(roles) && !"admin".equalsIgnoreCase(roles)) throw new IllegalArgumentException("roles invalide pour le personnel");
        checkValidite(identite, login, password);
        String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());
        
        try (Connection conn = db.getConnection()) {
            conn.setAutoCommit(false);
            try{
                Integer IdIdentite = identiteRoleRepo.insertIdentite(conn, identite);
                identiteRoleRepo.registerCompte(conn, identite, login.trim(), passwordHash);
                Integer Role = sampleRepo.findRoleByTitle(conn, roles);
                identiteRoleRepo.insertIdentiteRole(conn, IdIdentite, Role);
                conn.commit();
                return IdIdentite;
            } catch(SQLException e){
                conn.rollback();
                throw traduire(e);
            } catch (RuntimeException e){
                conn.rollback();
                throw e;
            }
        } 
    }

    
}
