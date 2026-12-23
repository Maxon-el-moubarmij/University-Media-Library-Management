package mediatheque.service;
import mediatheque.model.Document;

public class Mediatheque {
    private static String nomMediatheque="Bibliothèque Centrale d'USTHB";
    public static final int DUREE_MAX_EMPRUNT = 10;
    
    public Document rechercherDocument(int code){
        // TODO: Implement the search once document storage is added.
       return null;
    }
    

    public Document rechercherDocument(String titre){
        // TODO: Implement the search once document storage is added.
        return null;
    }

    public Document rechercherDocument(String titre, int annee){
        // TODO: Implement the search once document storage is added.
        return null;
    }

    public static void afficherNomMediatheque(){
        System.out.println("Nom Mediatheque: " + nomMediatheque);
    }


}
