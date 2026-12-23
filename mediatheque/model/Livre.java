package mediatheque.model;

public class Livre extends Document {
    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, boolean disponible, String auteur, int nombrePages){
        super(code, titre, anneePublication, disponible);
        setAuteur(auteur);
        setNombrePages(nombrePages);
    }

    public String getAuteur(){
        return auteur;
    }

    public void setAuteur(String auteur){
        if(auteur != null && !auteur.isEmpty()){
            this.auteur=auteur;
        }
        else{
            System.out.println("ERROR : please enter a valid author ");
        }
    }

    public int getNombrePages(){
        return nombrePages;
    }

    public void setNombrePages(int nombrePages){
        if(nombrePages > 0){
            this.nombrePages=nombrePages;
        }
        else{
            System.out.println("ERROR : please enter a valid number of pages ");
        }
    }

    public void displayLivre(){
        displayDocument();
        System.out.println("Auteur: " + auteur);
        System.out.println("Nombre Pages: " + nombrePages);
    }

    

}
