package mediatheque.service;

import java.util.ArrayList;

import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Emprunt;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.util.Validation;

public class Mediatheque {

    // Part II - One name belongs to the class. The static getter works before
    // the application has constructed its first library.
    private static final String nomMediatheque = "USTHB University Media Library";

    private final ArrayList<Document> documents = new ArrayList<Document>();
    private final ArrayList<Adherent> adherents = new ArrayList<Adherent>();
    private final ArrayList<String> historique = new ArrayList<String>();

    public static String getNomMediatheque() {
        return nomMediatheque;
    }

    public boolean ajouterDocument(Document document) {
        if (document == null || documentExiste(document.getCode())) {
            return false;
        }
        documents.add(document);
        noter("Added " + document.getIdentification() + " \"" + document.getTitre() + "\"");
        return true;
    }

    public boolean supprimerDocument(int code) {
        Document document = rechercherDocument(code);
        if (document == null || !document.estDisponible()) {
            return false;
        }
        documents.remove(document);
        noter("Removed " + document.getIdentification() + " \"" + document.getTitre() + "\"");
        return true;
    }

    public boolean ajouterAdherent(Adherent adherent) {
        if (adherent == null || !Validation.estPositif(adherent.getId()) || rechercherAdherent(adherent.getId()) != null || emailUtilise(adherent.getEmail())) {
            return false;
        }
        adherents.add(adherent);
        noter("Registered member " + adherent.getId() + " " + adherent.getNomComplet());
        return true;
    }

    public boolean emailUtilise(String email) {
    if (email == null) {
        return false;
    }

    for (int i = 0; i < adherents.size(); i++) {
        if (adherents.get(i).getEmail().equalsIgnoreCase(email)) {
            return true;
        }
    }
    return false;
}

    public Adherent rechercherAdherent(int id) {
        for (int i = 0; i < adherents.size(); i++) {
            Adherent adherent = adherents.get(i);
            if (adherent.getId() == id) {
                return adherent;
            }
        }
        return null;
    }

    /*
     * Q (Part III) Overloading: several methods with the SAME name but DIFFERENT
     * parameter lists. The compiler selects the signature from the argument types.
     * For example, 101 selects the code search and "101" selects the title search.
     * Changing only the return type cannot create another overload.
     * Overriding: a subclass redefines an inherited method with the SAME signature;
     * the version is chosen at run time from the real type of the object.
     *
     * Q (Part IV) null means "this reference points to no object"; calling a method
     * on it throws NullPointerException. An instantiated object exists in memory and
     * can be used. That is why every search result is tested before use.
     */
    public Document rechercherDocument(int code) {
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            if (document.getCode() == code) {
                return document;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre) {
        if (!Validation.estTexteValide(titre)) {
            return null;
        }
        String cherche = Validation.normaliser(titre);
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            if (document.getTitre().equalsIgnoreCase(cherche)) {
                return document;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre, int annee) {
        ArrayList<Document> resultats = rechercherTous(titre, annee);
        if (resultats.isEmpty()) {
            return null;
        }
        return resultats.get(0);
    }

    public ArrayList<Document> rechercherTous(String titre, int annee) {
        ArrayList<Document> resultats = new ArrayList<Document>();
        if (!Validation.estTexteValide(titre)) {
            return resultats;
        }
        String cherche = Validation.normaliser(titre);
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            if (document.getTitre().equalsIgnoreCase(cherche) && document.getAnneePublication() == annee) {
                resultats.add(document);
            }
        }
        return resultats;
    }

    public ArrayList<Document> rechercherParMotCle(String motCle) {
        ArrayList<Document> resultats = new ArrayList<Document>();
        if (!Validation.estTexteValide(motCle)) {
            return resultats;
        }
        String cherche = Validation.normaliser(motCle).toLowerCase();
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            if (document.getTitre().toLowerCase().contains(cherche)) {
                resultats.add(document);
            }
        }
        return resultats;
    }

    public boolean documentExiste(int code) {
        return rechercherDocument(code) != null;
    }

    public boolean verifierDisponibilite(int code) {
        final Document document = rechercherDocument(code);

        /*
         * Q (Part VIII) Verification is in scope from its declaration to the end
         * of this block inside verifierDisponibilite().
         * It can use local variables of that method only if they are final or
         * effectively final (never reassigned), because it captures their value.
         */
        class Verification {

            boolean estDisponible() {
                return document != null && document.estDisponible();
            }
        }

        return new Verification().estDisponible();
    }

    public ResultatEmprunt emprunterDocument(int code, int idAdherent) {
        Document document = rechercherDocument(code);
        Adherent adherent = rechercherAdherent(idAdherent);
        ResultatEmprunt resultat = RegleEmprunt.verifier(document, adherent, nombreEmprunts(idAdherent));
        if (resultat == ResultatEmprunt.OK) {
            if (document.emprunterPar(adherent, RegleEmprunt.DUREE_MAX_EMPRUNT)) {
                noter("Member " + idAdherent + " borrowed " + document.getIdentification());
            }
        }
        return resultat;
    }

    public ResultatRetour retournerDocument(int code) {
        return retournerDocument(code, 0);
    }

    public ResultatRetour retournerDocument(int code, int joursEmprunt) {
        Document document = rechercherDocument(code);
        if (document == null) {
            return new ResultatRetour(false, "No document has this code.");
        }
        Emprunt emprunt = document.getEmprunt();
        if (!document.retourner()) {
            return new ResultatRetour(false, "This document is not borrowed.");
        }
        int retard = RegleEmprunt.joursDeRetard(joursEmprunt);
        if (emprunt == null) {
            noter("Returned " + document.getIdentification());
        } else {
            noter("Member " + emprunt.getAdherent().getId() + " returned " + document.getIdentification());
        }
        String message;
        if (retard > 0) {
            message = "Document returned LATE by " + retard + " day(s).";
        } else {
            message = "Document returned on time.";
        }
        return new ResultatRetour(true, message);
    }

    public Emprunt getEmprunt(int code) {
        Document document = rechercherDocument(code);
        if (document == null) {
            return null;
        }
        return document.getEmprunt();
    }

    public int nombreEmprunts(int idAdherent) {
        int total = 0;
        for (int i = 0; i < documents.size(); i++) {
            Emprunt emprunt = documents.get(i).getEmprunt();
            if (emprunt != null && emprunt.getAdherent().getId() == idAdherent) {
                total++;
            }
        }
        return total;
    }

    /*
     * Q (Part VI) Polymorphism: the variable type is Document, but Java runs the
     * afficherDetails() of the real object (Livre or Revue), chosen at run time.
     * One loop therefore handles every document type.
     */
    public void afficherTousLesDocuments() {
        if (documents.isEmpty()) {
            System.out.println("The library has no documents yet.");
            return;
        }
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            document.afficherDetails();
            Emprunt emprunt = document.getEmprunt();
            if (emprunt != null) {
                System.out.println("  Borrowed by : " + emprunt.getAdherent().getNomComplet()
                        + " (max " + emprunt.getDureeJours() + " days)");
            }
        }
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        for (int i = 0; i < adherents.size(); i++) {
            Adherent adherent = adherents.get(i);
            System.out.println("  " + adherent + " | loans: " + nombreEmprunts(adherent.getId()));
        }
    }

    public ArrayList<String> getHistorique() {
        return new ArrayList<String>(historique);
    }

    private void noter(String operation) {
        historique.add("#" + (historique.size() + 1) + " - " + operation);
    }

    // Count the current catalogue, independently of other libraries and demo objects.
    public Statistiques statistiques() {
        int livres = 0;
        int revues = 0;
        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            if (document instanceof Livre) {
                livres++;
            } else if (document instanceof Revue) {
                revues++;
            }
        }
        return new Statistiques(documents.size(), livres, revues, adherents.size());
    }

    /*
     * Q (Part VIII) A non-static inner class needs an instance of the outer class and
     * can use its instance fields. A static nested class needs no outer instance and
     * can use only the static members of the outer class directly. Unlike
     * document.new Historique(), new Mediatheque.Statistiques() has no enclosing
     * object. statistiques() passes in a snapshot of one catalogue's counts.
     */
    public static class Statistiques {
        private final int totalDocuments;
        private final int totalLivres;
        private final int totalRevues;
        private final int totalAdherents;

        // At startup no Mediatheque instance is needed for the empty snapshot.
        public Statistiques() {
            this(0, 0, 0, 0);
        }

        private Statistiques(int documents, int livres, int revues, int adherents) {
            totalDocuments = documents;
            totalLivres = livres;
            totalRevues = revues;
            totalAdherents = adherents;
        }

        public void afficherNombreTotalDocuments() {
            System.out.println("  Documents : " + totalDocuments);
        }

        public void afficherNombreLivres() {
            System.out.println("  Books     : " + totalLivres);
        }

        public void afficherNombreRevues() {
            System.out.println("  Journals  : " + totalRevues);
        }

        public void afficherNombreAdherents() {
            System.out.println("  Members   : " + totalAdherents);
        }

        public void afficherTout() {
            afficherNombreTotalDocuments();
            afficherNombreLivres();
            afficherNombreRevues();
            afficherNombreAdherents();
        }
    }
}
