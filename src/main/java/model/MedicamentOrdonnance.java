package model;

import java.util.ArrayList;
import java.util.List;

public class MedicamentOrdonnance {
    private Ordonnance ordonnance;   // Clé primaire composite (partie 1)
    private Medicament medicament;  // Clé primaire composite (partie 2)
    private String posologie;
    private Integer nb_jours;        // Soumis à la contrainte CHECK (> 0)
    public MedicamentOrdonnance() {
    }
    public MedicamentOrdonnance(Ordonnance ordonnance, Medicament medicament, String posologie, Integer nb_jours) {
        this.ordonnance = ordonnance;
        this.medicament = medicament;
        this.posologie = posologie;
        this.nb_jours = nb_jours;
    }
    public Ordonnance getOrdonnance() {
        return ordonnance;
    }
    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }
    public Medicament getMedicament() {
        return medicament;
    }
    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }
    public String getPosologie() {
        return posologie;
    }
    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }
    public Integer getNb_jours() {
        return nb_jours;
    }
    public void setNb_jours(Integer nb_jours) {
        this.nb_jours = nb_jours;
    }
    
    
}
