package mediatheque.model;

import mediatheque.util.Validation;

public class Adherent {

    private final int id;
    private String nom;
    private String prenom;
    private String email;

    public Adherent(int id, String nom, String prenom, String email) {
        this.id = Validation.positif(id, "ID");
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public final void setNom(String nom) {
        this.nom = Validation.nom(nom, "Last name");
    }

    public String getPrenom() {
        return prenom;
    }

    public final void setPrenom(String prenom) {
        this.prenom = Validation.nom(prenom, "First name");
    }

    public String getEmail() {
        return email;
    }

    public final void setEmail(String email) {
        this.email = Validation.email(email);
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + getNomComplet() + ", email=" + email + "]";
    }
}
