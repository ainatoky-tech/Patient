package model;

public class Identite {
    private Integer id;
    private String nom,prenom,adresse;
    private Integer age;
    private Genre id_genre;
    public Identite() {
    }
    public Identite(Integer id, String nom, String prenom, String adresse, Integer age, Genre id_genre) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.age = age;
        this.id_genre = id_genre;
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
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public Genre getId_genre() {
        return id_genre;
    }
    public void setId_genre(Genre id_genre) {
        this.id_genre = id_genre;
    }
    
}
