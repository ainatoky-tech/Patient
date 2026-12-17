package model;

public class Ordonnance {
    private Integer id;
    private Consultation consultation;   // Mappe la FK id_consultation
    public Ordonnance() {
    }
    public Ordonnance(Integer id, Consultation consultation) {
        this.id = id;
        this.consultation = consultation;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Consultation getConsultation() {
        return consultation;
    }
    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }
    
}
