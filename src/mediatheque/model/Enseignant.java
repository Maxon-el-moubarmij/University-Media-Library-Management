package mediatheque.model;

import mediatheque.util.Validation;

public class Enseignant extends Adherent {

    private String departement;

    public Enseignant(int id, String nom, String prenom, String email, String departement) {
        super(id, nom, prenom, email);
        setDepartement(departement);
    }

    public String getDepartement() {
        return departement;
    }

    public final void setDepartement(String departement) {
        this.departement = Validation.texte(departement, "Department");
    }

    @Override
    public String toString() {
        return "Teacher " + super.toString() + " department=" + departement;
    }
}
