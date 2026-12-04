package model;

public class Roles {
    private Integer id;
    private String titre;
    public Roles() {
    }
    public Roles(Integer id, String titre) {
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
