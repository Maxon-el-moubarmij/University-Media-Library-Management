package mediatheque.util;

import java.util.Scanner;

public class Saisie {

    public static final String ANNULER = "*";
    public static final int CODE_ANNULE = -1;

    private final Scanner scanner;

    public Saisie(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean aUneLigne() {
        return scanner.hasNextLine();
    }

    public String ligne(String invite) {
        System.out.print(invite);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String valeur = scanner.nextLine().trim();
        if (valeur.equals(ANNULER)) {
            return null;
        }
        return valeur;
    }

    // Part V - Read a complete line for every answer so that numeric input
    // never leaves a pending newline. Invalid data repeats only this prompt.
    public int entierPositif(String invite, String champ) {
        while (true) {
            String entree = ligne(invite);
            if (entree == null) {
                return CODE_ANNULE;
            }
            if (!Validation.estEntier(entree)) {
                System.out.println("  ! Please enter a whole number.");
            } else {
                int valeur = Integer.parseInt(entree);
                if (Validation.estPositif(valeur)) {
                    return valeur;
                }
                System.out.println("  ! " + champ + " must be greater than 0.");
            }
        }
    }

    public int annee(String invite) {
        while (true) {
            String entree = ligne(invite);
            if (entree == null) {
                return CODE_ANNULE;
            }
            if (!Validation.estEntier(entree)) {
                System.out.println("  ! Please enter a whole number.");
            } else {
                int valeur = Integer.parseInt(entree);
                if (Validation.estAnneeValide(valeur)) {
                    return valeur;
                }
                System.out.println("  ! Year must be between " + Validation.ANNEE_MIN + " and " + Validation.ANNEE_MAX + ".");
            }
        }
    }

    public String texte(String invite, String champ) {
        while (true) {
            String valeur = ligne(invite);
            if (valeur == null) {
                return null;
            }
            if (Validation.estTexteValide(valeur)) {
                return Validation.normaliser(valeur);
            }
            System.out.println("  ! " + champ + " cannot be empty.");
        }
    }

    public String nom(String invite, String champ) {
        while (true) {
            String valeur = ligne(invite);
            if (valeur == null) {
                return null;
            }
            if (Validation.estNomValide(valeur)) {
                return Validation.normaliser(valeur);
            }
            System.out.println("  ! " + champ + " may contain only letters, spaces, hyphens and apostrophes.");
        }
    }

    public String email(String invite) {
        while (true) {
            String valeur = ligne(invite);
            if (valeur == null) {
                return null;
            }
            if (Validation.estEmailValide(valeur)) {
                return valeur.trim();
            }
            System.out.println("  ! Invalid email address (example: name@usthb.dz).");
        }
    }
}
