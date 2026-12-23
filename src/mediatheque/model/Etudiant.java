package mediatheque.model;

import mediatheque.util.Validation;

public class Etudiant extends Adherent {

    private String filiere;

    public Etudiant(int id, String nom, String prenom, String email, String filiere) {
        super(id, nom, prenom, email);
        setFiliere(filiere);
    }

    public String getFiliere() {
        return filiere;
    }

    public final void setFiliere(String filiere) {
        this.filiere = Validation.texte(filiere, "Field of study");
    }

    @Override
    public String toString() {
        return "Student " + super.toString() + " field=" + filiere;
    }
}
