package mediatheque.model;

public class Document {
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;
    private static int nbDocuments = 0;

    public Document(int code, String titre, int anneePublication, boolean disponible) {
    this.code = code;
    setTitre(titre);
    setAnneePublication(anneePublication);
    this.disponible = disponible;
    nbDocuments++;
    }

    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }

    
    public int getCode(){
        return code;
    }

    public String getTitre(){
        return titre;
    }

    public int getAnneePublication(){
        return anneePublication;
    }

    public boolean getDisponible(){
        return disponible;
    }

    public void setTitre(String titre){
        if(titre != null && !titre.isEmpty()){
            this.titre=titre;
        }
        else{
            System.out.println("ERROR : please enter a valid title ");
        }
    }

    public void setAnneePublication(int anneePublication){
        if(anneePublication > 0){
            this.anneePublication=anneePublication;

        }
        else{
            System.out.println("ERROR : please enter a valid date ");
        }
    }

    // helper method to display common information
    protected void afficherInfosCommunes() {
        System.out.println("Code: " + code);
        System.out.println("Titre: " + titre);
        System.out.println("Annee Publication: " + anneePublication);
        System.out.println("Disponible: " + disponible);
    }

    public void displayDocument(){
        afficherInfosCommunes();
    }

    public static void afficherNombreDocuments(){
        System.out.println("Nombre de documents: " + nbDocuments);
    }


    
}