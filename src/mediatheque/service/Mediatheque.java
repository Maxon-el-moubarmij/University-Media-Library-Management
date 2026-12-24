package mediatheque.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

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

    private final List<Document> documents = new ArrayList<>();
    private final List<Adherent> adherents = new ArrayList<>();
    private final List<String> historique = new ArrayList<>();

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
        if (adherent == null || rechercherAdherent(adherent.getId()) != null
                || emailUtilise(adherent.getEmail())) {
            return false;
        }
        adherents.add(adherent);
        noter("Registered member " + adherent.getId() + " " + adherent.getNomComplet());
        return true;
    }

    public boolean emailUtilise(String email) {
        for (Adherent adherent : adherents) {
            if (adherent.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    public Adherent rechercherAdherent(int id) {
        for (Adherent adherent : adherents) {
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
        for (Document document : documents) {
            if (document.getCode() == code) {
                return document;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre) {
        if (titre == null) {
            return null;
        }
        String cherche = Validation.normaliser(titre);
        for (Document document : documents) {
            if (document.getTitre().equalsIgnoreCase(cherche)) {
                return document;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre, int annee) {
        List<Document> resultats = rechercherTous(titre, annee);
        return resultats.isEmpty() ? null : resultats.get(0);
    }

    public List<Document> rechercherTous(String titre, int annee) {
        List<Document> resultats = new ArrayList<>();
        if (titre == null) {
            return resultats;
        }
        String cherche = Validation.normaliser(titre);
        for (Document document : documents) {
            if (document.getTitre().equalsIgnoreCase(cherche) && document.getAnneePublication() == annee) {
                resultats.add(document);
            }
        }
        return resultats;
    }

    public List<Document> rechercherParMotCle(String motCle) {
        List<Document> resultats = new ArrayList<>();
        if (motCle == null || motCle.trim().isEmpty()) {
            return resultats;
        }
        String cherche = Validation.normaliser(motCle).toLowerCase(Locale.ROOT);
        for (Document document : documents) {
            if (document.getTitre().toLowerCase(Locale.ROOT).contains(cherche)) {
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
            document.emprunterPar(adherent, RegleEmprunt.dateRetourPrevue(LocalDate.now()));
            noter("Member " + idAdherent + " borrowed " + document.getIdentification());
        }
        return resultat;
    }

    public ResultatRetour retournerDocument(int code) {
        return retournerDocument(code, LocalDate.now());
    }

    public ResultatRetour retournerDocument(int code, LocalDate dateRetour) {
        Document document = rechercherDocument(code);
        if (document == null) {
            return new ResultatRetour(false, "No document has this code.");
        }
        if (dateRetour == null) {
            return new ResultatRetour(false, "A return date is required.");
        }
        Emprunt emprunt = document.getEmprunt();
        if (!document.retourner()) {
            return new ResultatRetour(false, "This document is not borrowed.");
        }
        long retard = emprunt == null ? 0
                : RegleEmprunt.joursDeRetard(emprunt.getDateRetourPrevue(), dateRetour);
        noter((emprunt == null ? "Returned " : "Member " + emprunt.getAdherent().getId() + " returned ")
                + document.getIdentification());
        String message = "Document returned" + (retard > 0 ? " LATE by " + retard + " day(s)." : " on time.");
        return new ResultatRetour(true, message);
    }

    public Emprunt getEmprunt(int code) {
        Document document = rechercherDocument(code);
        return document == null ? null : document.getEmprunt();
    }

    public int nombreEmprunts(int idAdherent) {
        int total = 0;
        for (Document document : documents) {
            Emprunt emprunt = document.getEmprunt();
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
        for (Document document : documents) {
            document.afficherDetails();
            Emprunt emprunt = document.getEmprunt();
            if (emprunt != null) {
                System.out.println("  Borrowed by : " + emprunt.getAdherent().getNomComplet()
                        + " (due " + emprunt.getDateRetourPrevue() + ")");
            }
        }
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        for (Adherent adherent : adherents) {
            System.out.println("  " + adherent + " | loans: " + nombreEmprunts(adherent.getId()));
        }
    }

    public List<String> getHistorique() {
        return Collections.unmodifiableList(historique);
    }

    private void noter(String operation) {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        historique.add(date + "  " + operation);
    }

    // Count the current catalogue, independently of other libraries and demo objects.
    public Statistiques statistiques() {
        int livres = 0;
        int revues = 0;
        for (Document document : documents) {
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
