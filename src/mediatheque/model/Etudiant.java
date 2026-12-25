package mediatheque.model;

import mediatheque.util.Validation;

public class Etudiant extends Adherent {

    private String filiere;

    public Etudiant(int id, String nom, String prenom, String email, String filiere) {
        super(id, nom, prenom, email);
        this.filiere = "Unknown";
        setFiliere(filiere);
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        if (Validation.estTexteValide(filiere)) {
            this.filiere = Validation.normaliser(filiere);
        } else {
            System.out.println("Invalid field of study.");
        }
    }

    @Override
    public String toString() {
        return "Student " + super.toString() + " field=" + filiere;
    }
}
