package model;

import java.util.ArrayList;
import java.util.List;

public class MaladieSymptome {
    private Maladie maladie;         // Mappe id_maladie
    private List<Symptome> symptomes = new ArrayList<>() ; // Regroupe la liste des symptômes associés à cette maladie
    public MaladieSymptome() {
    }
    public MaladieSymptome(Maladie maladie, List<Symptome> symptomes) {
        this.maladie = maladie;
        this.symptomes = symptomes;
    }
    public Maladie getMaladie() {
        return maladie;
    }
    public void setMaladie(Maladie maladie) {
        this.maladie = maladie;
    }
    public List<Symptome> getSymptomes() {
        return symptomes;
    }
    public void setSymptomes(List<Symptome> symptomes) {
        this.symptomes = symptomes;
    }
    
}
