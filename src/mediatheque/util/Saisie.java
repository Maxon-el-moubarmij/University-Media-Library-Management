package mediatheque.util;

import java.util.Scanner;

public class Saisie {

    public static final String ANNULER = "*";

    private final Scanner scanner;

    public Saisie(Scanner scanner) {
        this.scanner = scanner;
    }

    public String ligne(String invite) {
        System.out.print(invite);
        String valeur = scanner.nextLine().trim();
        if (valeur.equals(ANNULER)) {
            throw new AnnulationException();
        }
        return valeur;
    }

    // Part V - Read a complete line for every answer so that numeric input
    // never leaves a pending newline. Invalid data repeats only this prompt.
    private int entier(String invite) {
        while (true) {
            try {
                return Integer.parseInt(ligne(invite));
            } catch (NumberFormatException e) {
                System.out.println("  ! Please enter a whole number.");
            }
        }
    }

    public int entierPositif(String invite, String champ) {
        while (true) {
            try {
                return Validation.positif(entier(invite), champ);
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }

    public int annee(String invite) {
        while (true) {
            try {
                return Validation.annee(entier(invite));
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }

    public String texte(String invite, String champ) {
        while (true) {
            try {
                return Validation.texte(ligne(invite), champ);
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }

    public String nom(String invite, String champ) {
        while (true) {
            try {
                return Validation.nom(ligne(invite), champ);
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }

    public String email(String invite) {
        while (true) {
            try {
                return Validation.email(ligne(invite));
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }
}
