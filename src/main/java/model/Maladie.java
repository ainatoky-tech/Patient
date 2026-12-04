package model;

public class Maladie {
    private Integer id;
    private String titre;
    public Maladie() {
    }
    public Maladie(Integer id, String titre) {
        this.id = id;
        this.titre = titre;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
}
