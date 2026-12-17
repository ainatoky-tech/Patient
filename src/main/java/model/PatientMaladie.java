package model;

import java.sql.Date;

public class PatientMaladie {
    private Integer id;
    private Patient patient;          // Mappe id_patient
    private Maladie maladie;          // Mappe id_maladie
    private Date date_diagnostic;
    private Date date_guerison; // Peut être NULL (si le patient est toujours malade)
    public PatientMaladie() {
    }
    public PatientMaladie(Integer id, Patient patient, Maladie maladie, Date date_diagnostic, Date date_guerison) {
        this.id = id;
        this.patient = patient;
        this.maladie = maladie;
        this.date_diagnostic = date_diagnostic;
        this.date_guerison = date_guerison;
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
    public Maladie getMaladie() {
        return maladie;
    }
    public void setMaladie(Maladie maladie) {
        this.maladie = maladie;
    }
    public Date getDate_diagnostic() {
        return date_diagnostic;
    }
    public void setDate_diagnostic(Date date_diagnostic) {
        this.date_diagnostic = date_diagnostic;
    }
    public Date getDate_guerison() {
        return date_guerison;
    }
    public void setDate_guerison(Date date_guerison) {
        this.date_guerison = date_guerison;
    }
    
}
