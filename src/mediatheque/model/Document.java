package mediatheque.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import mediatheque.util.Validation;

/*
 * Q (Part VII) Instantiating Document directly, e.g. new Document(1, "A", 2020):
 * compile error "Document is abstract; cannot be instantiated".
 * An abstract class is an incomplete concept; only Livre and Revue can be created.
 *
 * Q (Part VI) toString() and equals() from Object:
 * By default toString() returns ClassName@hash and equals() compares references.
 * They are overridden to give a readable description and to compare documents by code.
 */
public abstract class Document implements Empruntable {

    private static int nbDocuments = 0;

    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible = true;
    private Emprunt emprunt;
    private final List<String> operations = new ArrayList<>();

    protected Document(int code) {
        this(code, "Untitled");
    }

    protected Document(int code, String titre) {
        this(code, titre, LocalDate.now().getYear());
    }

    protected Document(int code, String titre, int anneePublication) {
        this.code = Validation.positif(code, "Code");
        this.titre = Validation.texte(titre, "Title");
        this.anneePublication = Validation.annee(anneePublication);
        nbDocuments++;
        noter("Created");
    }

    public static int getNbDocuments() {
        return nbDocuments;
    }

    public static void afficherNombreDocuments() {
        System.out.println("Document objects created since start: " + nbDocuments);
    }

    public final int getCode() {
        return code;
    }

    /*
     * Q (Part II) Overriding a final method, e.g. declaring getIdentification() in Livre:
     * compile error "getIdentification() in Livre cannot override
     * getIdentification() in Document; overridden method is final".
     */
    public final String getIdentification() {
        return "DOC-" + code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = Validation.texte(titre, "Title");
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = Validation.annee(anneePublication);
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    @Override
    public boolean emprunter() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        noter("Borrowed");
        return true;
    }

    @Override
    public boolean retourner() {
        if (disponible) {
            return false;
        }
        disponible = true;
        emprunt = null;
        noter("Returned");
        return true;
    }

    public boolean emprunterPar(Adherent adherent, LocalDate dateRetourPrevue) {
        if (adherent == null || !emprunter()) {
            return false;
        }
        emprunt = new Emprunt(adherent, dateRetourPrevue);
        noter("Lent to member " + adherent.getId() + ", due " + dateRetourPrevue);
        return true;
    }

    public Emprunt getEmprunt() {
        return emprunt;
    }

    private void noter(String operation) {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        operations.add(date + "  " + operation);
    }

    public abstract void afficherDetails();

    protected void afficherChampsCommuns() {
        System.out.println("  Code        : " + code);
        System.out.println("  Title       : " + titre);
        System.out.println("  Year        : " + anneePublication);
        System.out.println("  Status      : " + (disponible ? "available" : "borrowed"));
    }

    @Override
    public String toString() {
        return "code=" + code + ", title=" + titre + ", year=" + anneePublication
                + ", " + (disponible ? "available" : "borrowed");
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }
        if (autre == null || getClass() != autre.getClass()) {
            return false;
        }
        return code == ((Document) autre).code;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(code);
    }

    /*
     * Q (Part VIII) Inner class and outer class:
     * A non-static inner class instance is always bound to one Document instance
     * (created with document.new Historique()) and can read its private fields directly.
     */
    public class Historique {

        public void afficherHistorique() {
            System.out.println("History of \"" + titre + "\" (code " + code + "):");
            for (String operation : operations) {
                System.out.println("  - " + operation);
            }
        }
    }
}
