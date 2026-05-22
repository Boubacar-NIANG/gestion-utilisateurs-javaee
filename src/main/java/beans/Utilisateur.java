package beans;

import java.io.Serializable;

public class Utilisateur implements Serializable {

    private int id;
    private String nom;
    private String prenom;
    private String login;
    private String password;

    // Constructeur vide obligatoire (JSP / JavaBeans)
    public Utilisateur() {
    }

    // Constructeur sans id (ajout)
    public Utilisateur(String nom, String prenom, String login, String password) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.password = password;
    }

    // Constructeur complet
    public Utilisateur(int id, String nom, String prenom, String login, String password) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.password = password;
    }

    // Getters & Setters (OBLIGATOIRES pour JSP / EL)
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }
}
