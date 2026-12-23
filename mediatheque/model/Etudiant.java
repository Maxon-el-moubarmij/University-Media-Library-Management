package mediatheque.model;

public class Etudiant extends Adherent {
    private String matricule;
    private String filiere;
    private String niveau;

   public Etudiant(int id, String nom, String prenom, String email, String matricule, String filiere, String niveau){
        super(id, nom, prenom, email);
        setMatricule(matricule);
        setFiliere(filiere);
        setNiveau(niveau);
    } 

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        if(matricule != null && !matricule.isEmpty()){
            this.matricule = matricule;
        }
        else{
            System.out.println("ERROR : please enter a valid matricule ");
        }
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        if(filiere != null && !filiere.isEmpty()){
            this.filiere = filiere;
        }
        else{
            System.out.println("ERROR : please enter a valid filiere ");
        }
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        if(niveau != null && !niveau.isEmpty()){
            this.niveau = niveau;
        }
        else{
            System.out.println("ERROR : please enter a valid level ");
        }
    }

    public void displayEtudiant(){
        displayAdherent();
        System.out.println("Matricule: " + matricule);
        System.out.println("Filiere: " + filiere);
        System.out.println("Niveau: " + niveau);
    }

    

} 
    

