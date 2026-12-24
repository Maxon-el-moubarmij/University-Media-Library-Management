package mediatheque.model;

import mediatheque.util.Validation;

public class Livre extends Document {

    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, String auteur, int nombrePages) {
        super(verifier(code, auteur, nombrePages), titre, anneePublication);
        setAuteur(auteur);
        setNombrePages(nombrePages);
    }

    public Livre(int code, String titre) {
        super(code, titre);
        this.auteur = "Unknown";
        this.nombrePages = 0;
    }

    public Livre(int code) {
        super(code);
        this.auteur = "Unknown";
        this.nombrePages = 0;
    }

    // Check the book-specific values before super(...) increments nbDocuments.
    private static int verifier(int code, String auteur, int nombrePages) {
        Validation.nom(auteur, "Author");
        Validation.positif(nombrePages, "Number of pages");
        return code;
    }

    public String getAuteur() {
        return auteur;
    }

    public final void setAuteur(String auteur) {
        this.auteur = Validation.nom(auteur, "Author");
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public final void setNombrePages(int nombrePages) {
        this.nombrePages = Validation.positif(nombrePages, "Number of pages");
    }

    /*
     * Part II - Attempt to override a final method, question 5
     * @Override public String getIdentification() { return "BOOK-" + getCode(); }
     * javac rejects this override because Document.getIdentification() is final.
     * Livre inherits it and can call it, but cannot change its implementation.
     */

    @Override
    public void afficherDetails() {
        System.out.println("[BOOK]");
        afficherChampsCommuns();
        System.out.println("  Author      : " + auteur);
        System.out.println("  Pages       : " + (nombrePages == 0 ? "unknown" : nombrePages));
    }

    @Override
    public String toString() {
        return "Book [" + super.toString() + ", author=" + auteur + ", pages=" + (nombrePages == 0 ? "unknown" : nombrePages) + "]";
    }
}
