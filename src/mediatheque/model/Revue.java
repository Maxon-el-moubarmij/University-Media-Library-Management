package mediatheque.model;

import mediatheque.util.Validation;

public class Revue extends Document {

    private int numero;
    private String periodicite;

    public Revue(int code, String titre, int anneePublication, int numero, String periodicite) {
        super(code, titre, anneePublication);
        this.numero = 0;
        this.periodicite = "Unknown";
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

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (Validation.estPositif(numero)) {
            this.numero = numero;
        } else {
            System.out.println("Invalid issue number: must be positive.");
        }
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        if (Validation.estTexteValide(periodicite)) {
            this.periodicite = Validation.normaliser(periodicite);
        } else {
            System.out.println("Invalid frequency: cannot be empty.");
        }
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
