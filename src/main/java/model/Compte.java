package model;

public class Compte {
    private Integer id_compte;
    private Identite id_identite; // on ne prendra que le id donc autant utilisé l'objet complet pour le faire 
    private String login;
    private String password_hash;
    public Compte() {
    }
    public Compte(Integer id_compte, Identite id_identite, String login, String password_hash) {
        this.id_compte = id_compte;
        this.id_identite = id_identite;
        this.login = login;
        this.password_hash = password_hash;
    }
    public Integer getId_compte() {
        return id_compte;
    }
    public void setId_compte(Integer id_compte) {
        this.id_compte = id_compte;
    }
    public Identite getId_identite() {
        return id_identite;
    }
    public void setId_identite(Identite id_identite) {
        this.id_identite = id_identite;
    }
    public String getLogin() {
        return login;
    }
    public void setLogin(String login) {
        this.login = login;
    }
    public String getPassword_hash() {
        return password_hash;
    }
    public void setPassword_hash(String password_hash) {
        this.password_hash = password_hash;
    }
    
}
