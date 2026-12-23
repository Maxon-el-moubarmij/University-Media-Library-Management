package mediatheque.model;

public class Enseignant extends Adherent {
    private String specialite;
    private String departement;

    public Enseignant(int id, String nom, String prenom, String email, String specialite, String departement){
        super(id, nom, prenom, email);
        setSpecialite(specialite);
        setDepartement(departement);
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        if(specialite != null && !specialite.isEmpty()){
            this.specialite = specialite;
        }
        else{
            System.out.println("ERROR : please enter a valid specialty ");
        }
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        if(departement != null && !departement.isEmpty()){
            this.departement = departement;
        }
        else{
            System.out.println("ERROR : please enter a valid department ");
        }
    }

    public void displayEnseignant(){
        displayAdherent();
        System.out.println("Specialite: " + specialite);
        System.out.println("Departement: " + departement);
    }
    
}
