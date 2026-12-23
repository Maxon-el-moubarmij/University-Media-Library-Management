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
