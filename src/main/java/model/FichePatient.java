package model;

import java.util.Date;
import java.util.List;

public class FichePatient {
    private Integer id_fiche_patient, tensionDyastol, tensionSystol;
    private String code_patient;
    private List<Symptome> symptomes;
    private Identite id_Identite;
    private Date date_saisie;
    private Double temperature;
    public FichePatient() {
    }
    public FichePatient(Integer id_fiche_patient, Integer tensionDyastol, Integer tensionSystol, String code_patient,
            List<Symptome> symptomes, Identite id_Identite, Date date_saisie, Double temperature) {
        this.id_fiche_patient = id_fiche_patient;
        this.tensionDyastol = tensionDyastol;
        this.tensionSystol = tensionSystol;
        this.code_patient = code_patient;
        this.symptomes = symptomes;
        this.id_Identite = id_Identite;
        this.date_saisie = date_saisie;
        this.temperature = temperature;
    }
    public Integer getId_fiche_patient() {
        return id_fiche_patient;
    }
    public void setId_fiche_patient(Integer id_fiche_patient) {
        this.id_fiche_patient = id_fiche_patient;
    }
    public Integer getTensionDyastol() {
        return tensionDyastol;
    }
    public void setTensionDyastol(Integer tensionDyastol) {
        this.tensionDyastol = tensionDyastol;
    }
    public Integer getTensionSystol() {
        return tensionSystol;
    }
    public void setTensionSystol(Integer tensionSystol) {
        this.tensionSystol = tensionSystol;
    }
    public String getCode_patient() {
        return code_patient;
    }
    public void setCode_patient(String code_patient) {
        this.code_patient = code_patient;
    }
    public List<Symptome> getSymptomes() {
        return symptomes;
    }
    public void setSymptomes(List<Symptome> symptomes) {
        this.symptomes = symptomes;
    }
    public Identite getId_Identite() {
        return id_Identite;
    }
    public void setId_Identite(Identite id_Identite) {
        this.id_Identite = id_Identite;
    }
    public Date getDate_saisie() {
        return date_saisie;
    }
    public void setDate_saisie(Date date_saisie) {
        this.date_saisie = date_saisie;
    }
    public Double getTemperature() {
        return temperature;
    }
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
    
}
