package model;

import java.sql.Date;
import java.time.LocalDateTime;

public class Consultation {
    private Integer id;
    private Patient patient;             // Mappe la FK id_patient
    private Identite medecin;            // Mappe la FK id_medecin (qui pointe vers identite)
    private Etablissement etablissement; // Mappe la FK id_etablissement
    private LocalDateTime date_consultation;
    private Double temperature;          // numeric(4,1)
    private Double poids;                // numeric(5,2)
    private Integer pouls;
    private Integer tension_systol;
    private Integer tension_diastol;
    public Consultation() {
    }
    public Consultation(Integer id, Patient patient, Identite medecin, Etablissement etablissement,
            LocalDateTime date_consultation, Double temperature, Double poids, Integer pouls, Integer tension_systol,
            Integer tension_diastol) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.etablissement = etablissement;
        this.date_consultation = date_consultation;
        this.temperature = temperature;
        this.poids = poids;
        this.pouls = pouls;
        this.tension_systol = tension_systol;
        this.tension_diastol = tension_diastol;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    public Identite getMedecin() {
        return medecin;
    }
    public void setMedecin(Identite medecin) {
        this.medecin = medecin;
    }
    public Etablissement getEtablissement() {
        return etablissement;
    }
    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }
    public LocalDateTime getDate_consultation() {
        return date_consultation;
    }
    public void setDate_consultation(LocalDateTime date_consultation) {
        this.date_consultation = date_consultation;
    }
    public Double getTemperature() {
        return temperature;
    }
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
    public Double getPoids() {
        return poids;
    }
    public void setPoids(Double poids) {
        this.poids = poids;
    }
    public Integer getPouls() {
        return pouls;
    }
    public void setPouls(Integer pouls) {
        this.pouls = pouls;
    }
    public Integer getTension_systol() {
        return tension_systol;
    }
    public void setTension_systol(Integer tension_systol) {
        this.tension_systol = tension_systol;
    }
    public Integer getTension_diastol() {
        return tension_diastol;
    }
    public void setTension_diastol(Integer tension_diastol) {
        this.tension_diastol = tension_diastol;
    }
    
    
}
