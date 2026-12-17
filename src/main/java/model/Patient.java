package model;

import java.time.LocalDateTime;

public class Patient {
    private Integer id;
    private String code_patient; // patient0001 (Généré automatiquement)
    private Identite identite;
    private LocalDateTime date_saisie;
    public Patient() {
    }
    public Patient(Integer id, String code_patient, Identite identite, LocalDateTime date_saisie) {
        this.id = id;
        this.code_patient = code_patient;
        this.identite = identite;
        this.date_saisie = date_saisie;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCode_patient() {
        return code_patient;
    }
    public void setCode_patient(String code_patient) {
        this.code_patient = code_patient;
    }
    public Identite getIdentite() {
        return identite;
    }
    public void setIdentite(Identite identite) {
        this.identite = identite;
    }
    public LocalDateTime getDate_saisie() {
        return date_saisie;
    }
    public void setDate_saisie(LocalDateTime date_saisie) {
        this.date_saisie = date_saisie;
    }
    
    
    
}
