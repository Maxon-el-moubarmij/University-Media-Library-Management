package mediatheque.model;

import mediatheque.util.Validation;

public class Enseignant extends Adherent {

    private String departement;

    public Enseignant(int id, String nom, String prenom, String email, String departement) {
        super(id, nom, prenom, email);
        this.departement = "Unknown";
        setDepartement(departement);
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        if (Validation.estTexteValide(departement)) {
            this.departement = Validation.normaliser(departement);
        } else {
            System.out.println("Invalid department.");
        }
    }

    @Override
    public String toString() {
        return "Teacher " + super.toString() + " department=" + departement;
    }
}
