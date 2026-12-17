package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class IdentiteRole {
    private Identite id_identite;
    private Roles roles;
    private LocalDateTime deleted_at;
    
    public IdentiteRole() {
    }

    public IdentiteRole(Identite id_identite, Roles roles, LocalDateTime deleted_at) {
        this.id_identite = id_identite;
        this.roles = roles;
        this.deleted_at = deleted_at;
    }

    public Identite getId_identite() {
        return id_identite;
    }

    public void setId_identite(Identite id_identite) {
        this.id_identite = id_identite;
    }

    public Roles getRoles() {
        return roles;
    }

    public void setRoles(Roles roles) {
        this.roles = roles;
    }

    public LocalDateTime getDeleted_at() {
        return deleted_at;
    }

    public void setDeleted_at(LocalDateTime deleted_at) {
        this.deleted_at = deleted_at;
    }
    
}
