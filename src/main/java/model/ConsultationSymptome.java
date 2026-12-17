package model;

import java.util.ArrayList;
import java.util.List;

public class ConsultationSymptome {
    private Consultation consultation; // Clé primaire composite (partie 1)
    private List<Symptome> symptomes = new ArrayList<>() ;  // Clé primaire composite (partie 2) stockée en liste riche
    public ConsultationSymptome() {
    }
    public ConsultationSymptome(Consultation consultation, List<Symptome> symptomes) {
        this.consultation = consultation;
        this.symptomes = symptomes;
    }
    public Consultation getConsultation() {
        return consultation;
    }
    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }
    public List<Symptome> getSymptomes() {
        return symptomes;
    }
    public void setSymptomes(List<Symptome> symptomes) {
        this.symptomes = symptomes;
    }
    
}
