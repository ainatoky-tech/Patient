package model;

import java.util.List;

public class MaladieSymptome {
    private Integer id_ms;
    private Maladie id_maladie;
    private List<Symptome> symptomes;
    public MaladieSymptome() {
    }
    public MaladieSymptome(Integer id_ms, Maladie id_maladie, List<Symptome> symptomes) {
        this.id_ms = id_ms;
        this.id_maladie = id_maladie;
        this.symptomes = symptomes;
    }
    public Integer getId_ms() {
        return id_ms;
    }
    public void setId_ms(Integer id_ms) {
        this.id_ms = id_ms;
    }
    public Maladie getId_maladie() {
        return id_maladie;
    }
    public void setId_maladie(Maladie id_maladie) {
        this.id_maladie = id_maladie;
    }
    public List<Symptome> getSymptomes() {
        return symptomes;
    }
    public void setSymptomes(List<Symptome> symptomes) {
        this.symptomes = symptomes;
    }
    
}
