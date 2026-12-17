package model;

public class Etablissement {
    private Integer id;
    private String nom;
    public Etablissement() {
    }
    public Etablissement(Integer id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    
}
