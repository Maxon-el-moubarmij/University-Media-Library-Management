package mediatheque.model;

import java.util.ArrayList;

import mediatheque.util.Validation;

/*
 * Part VII - Abstract class, questions 4 and 5
 * Document d = new Document(1, "A", 2020);
 * javac rejects this expression because Document is abstract. Its constructors
 * initialize the common state, but afficherDetails() has no implementation here.
 * A concrete subclass such as Livre supplies that method and can be instantiated.
 */
public abstract class Document implements Empruntable {

    // Part II: this shared counter includes temporary objects. Removing a document
    // changes the catalogue size but does not undo its construction.
    private static int nbDocuments = 0;

    // The constructor assigns this identifier once. A later assignment is illegal.
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible = true;
    private Emprunt emprunt;
    private final ArrayList<String> operations = new ArrayList<String>();

    // Part III - All three constructors delegate to the same initialization path.
    // Subclasses can call these protected constructors with super(...). Private
    // fields remain accessible through the public methods that enforce validation.
    protected Document(int code) {
        this(code, "Untitled");
    }

    protected Document(int code, String titre) {
        this(code, titre, Validation.ANNEE_MAX);
    }

    protected Document(int code, String titre, int anneePublication) {
        this.code = Validation.estPositif(code) ? code : 1;
        this.titre = Validation.estTexteValide(titre) ? Validation.normaliser(titre) : "Untitled";
        this.anneePublication = Validation.estAnneeValide(anneePublication) ? anneePublication : Validation.ANNEE_MAX;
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

    // Part II - final keeps the document identifier format identical in every subclass.
    public final String getIdentification() {
        return "DOC-" + code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (Validation.estTexteValide(titre)) {
            this.titre = Validation.normaliser(titre);
        } else {
            System.out.println("Invalid title: cannot be empty.");
        }
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        if (Validation.estAnneeValide(anneePublication)) {
            this.anneePublication = anneePublication;
        } else {
            System.out.println("Invalid publication year.");
        }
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

    public boolean emprunterPar(Adherent adherent, int dureeJours) {
        if (adherent == null || dureeJours <= 0 || !disponible) {
            return false;
        }
        disponible = false;
        emprunt = new Emprunt(adherent, dureeJours);
        noter("Lent to member " + adherent.getId() + " (" + dureeJours + " days)");
        return true;
    }

    public Emprunt getEmprunt() {
        return emprunt;
    }

    private void noter(String operation) {
        operations.add("#" + (operations.size() + 1) + " - " + operation);
    }

    public abstract void afficherDetails();

    protected void afficherChampsCommuns() {
        System.out.println("  Code        : " + code);
        System.out.println("  Title       : " + titre);
        System.out.println("  Year        : " + anneePublication);
        System.out.println("  Status      : " + (disponible ? "available" : "borrowed"));
    }

    // Part VI - Object.toString() normally prints the class name, @ and the
    // hexadecimal hash code. Our version describes the common document fields.
    // Livre and Revue reuse it with super.toString() and add their own details.
    @Override
    public String toString() {
        return "code=" + code + ", title=" + titre + ", year=" + anneePublication
                + ", " + (disponible ? "available" : "borrowed");
    }

    // Part VI - Object.equals() tests reference identity by default. In this
    // model, two Document instances with the same code compare equal.
    // Using the immutable code for hashCode() ensures that equal objects
    // have the same hash even when their titles or loan status change.
    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }
        if (autre == null || !(autre instanceof Document)) {
            return false;
        }
        Document autreDoc = (Document) autre;
        return this.code == autreDoc.code;
    }

    @Override
    public int hashCode() {
        return code;
    }

    /*
     * Q (Part VIII) Inner class and outer class:
     * A non-static inner class instance is always bound to one Document instance
     * (created with document.new Historique()) and can read its private fields directly.
     */
    public class Historique {

        public void afficherHistorique() {
            System.out.println("History of \"" + titre + "\" (code " + code + "):");
            for (int i = 0; i < operations.size(); i++) {
                System.out.println("  " + operations.get(i));
            }
        }
    }
}
