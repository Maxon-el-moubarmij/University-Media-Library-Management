package mediatheque.model;

import mediatheque.util.Validation;

public class Revue extends Document {

    private int numero;
    private String periodicite;

    public Revue(int code, String titre, int anneePublication, int numero, String periodicite) {
        super(verifier(code, numero, periodicite), titre, anneePublication);
        setNumero(numero);
        setPeriodicite(periodicite);
    }

    public Revue(int code, String titre) {
        super(code, titre);
        this.numero = 0;
        this.periodicite = "Unknown";
    }

    public Revue(int code) {
        super(code);
        this.numero = 0;
        this.periodicite = "Unknown";
    }

    private static int verifier(int code, int numero, String periodicite) {
        Validation.positif(numero, "Issue number");
        Validation.texte(periodicite, "Frequency");
        return code;
    }

    public int getNumero() {
        return numero;
    }

    public final void setNumero(int numero) {
        this.numero = Validation.positif(numero, "Issue number");
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public final void setPeriodicite(String periodicite) {
        this.periodicite = Validation.texte(periodicite, "Frequency");
    }

    @Override
    public void afficherDetails() {
        System.out.println("[JOURNAL]");
        afficherChampsCommuns();
        System.out.println("  Issue       : " + (numero == 0 ? "unknown" : numero));
        System.out.println("  Frequency   : " + periodicite);
    }

    @Override
    public String toString() {
        return "Journal [" + super.toString() + ", issue=" + (numero == 0 ? "unknown" : numero) + ", frequency=" + periodicite + "]";
    }
}
