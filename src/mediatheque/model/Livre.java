package mediatheque.model;

import mediatheque.util.Validation;

public class Livre extends Document {

    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, String auteur, int nombrePages) {
        super(code, titre, anneePublication);
        this.auteur = "Unknown";
        this.nombrePages = 0;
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

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        if (Validation.estNomValide(auteur)) {
            this.auteur = Validation.normaliser(auteur);
        } else {
            System.out.println("Invalid author name.");
        }
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public void setNombrePages(int nombrePages) {
        if (Validation.estPositif(nombrePages)) {
            this.nombrePages = nombrePages;
        } else {
            System.out.println("Invalid number of pages: must be positive.");
        }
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
