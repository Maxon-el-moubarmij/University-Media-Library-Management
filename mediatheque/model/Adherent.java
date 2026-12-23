package mediatheque.model;

public class Adherent {
    private int id;
    private String nom;
    private String prenom;
    private String email;

    public Adherent(int id, String nom, String prenom, String email){
        this.id=id;
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
    }

    public int getId(){
        return id;
    }

    public String getNom(){
        return nom;
    }

    public String getPrenom(){
        return prenom;
    }

    public void setNom(String nom){
        if(nom != null && !nom.isEmpty()){
            this.nom=nom;
        }
        else{
            System.out.println("ERROR : please enter a valid name ");
        }
    }

    public void setPrenom(String prenom){
        if(prenom != null && !prenom.isEmpty()){
            this.prenom=prenom;
        }
        else{
            System.out.println("ERROR : please enter a valid first name ");
        }
    }
    
    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        if(email != null && !email.isEmpty()){
            this.email=email;
        }
        else{
            System.out.println("ERROR : please enter a valid email ");
        }
    }

    public void displayAdherent(){
        System.out.println("ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Prenom: " + prenom);
        System.out.println("Email: " + email);
    }
    
}
