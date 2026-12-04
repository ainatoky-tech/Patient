package model;

import java.util.List;

public class IdentiteRole {
    private Identite id_identite;
    private List<Roles> roles;
    public IdentiteRole() {
    }
    public IdentiteRole(Identite id_identite, List<Roles> roles) {
        this.id_identite = id_identite;
        this.roles = roles;
    }
    public Identite getId_identite() {
        return id_identite;
    }
    public void setId_identite(Identite id_identite) {
        this.id_identite = id_identite;
    }
    public List<Roles> getRoles() {
        return roles;
    }
    public void setRoles(List<Roles> roles) {
        this.roles = roles;
    }
    
    
}
