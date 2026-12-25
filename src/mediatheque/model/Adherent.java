package mediatheque.model;

import mediatheque.util.Validation;

public class Adherent {

    private  int id;
    private String nom;
    private String prenom;
    private String email;

    public Adherent(int id, String nom, String prenom, String email) {
        if(Validation.estPositif(id)) {
            this.id = id;
        } else {
            System.out.println("Invalid ID.");
        }
        this.nom = "Unknown";
        this.prenom = "Unknown";
        this.email = "unknown@usthb.dz";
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

    public void setNom(String nom) {
        if (Validation.estNomValide(nom)) {
            this.nom = Validation.normaliser(nom);
        } else {
            System.out.println("Invalid last name.");
        }
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (Validation.estNomValide(prenom)) {
            this.prenom = Validation.normaliser(prenom);
        } else {
            System.out.println("Invalid first name.");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (Validation.estEmailValide(email)) {
            this.email = email.trim();
        } else {
            System.out.println("Invalid email address.");
        }
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + getNomComplet() + ", email=" + email + "]";
    }
}
