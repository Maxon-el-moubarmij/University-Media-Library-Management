package mediatheque.util;

import java.time.LocalDate;

public final class Validation {

    public static final int ANNEE_MIN = 1450;

    private Validation() {
    }

    public static int positif(int valeur, String champ) {
        if (valeur <= 0) {
            throw new IllegalArgumentException(champ + " must be greater than 0.");
        }
        return valeur;
    }

    public static int annee(int annee) {
        int max = LocalDate.now().getYear();
        if (annee < ANNEE_MIN || annee > max) {
            throw new IllegalArgumentException("Year must be between " + ANNEE_MIN + " and " + max + ".");
        }
        return annee;
    }

    public static String texte(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException(champ + " cannot be empty.");
        }
        return normaliser(valeur);
    }

    public static String normaliser(String valeur) {
        return valeur.trim().replaceAll("\\s+", " ");
    }

    public static String nom(String valeur, String champ) {
        String propre = texte(valeur, champ);
        if (!propre.matches("\\p{L}[\\p{L}\\p{M} '\u2019\\-]*")) {
            throw new IllegalArgumentException(champ + " may contain only letters, spaces, hyphens and apostrophes.");
        }
        return propre;
    }

    public static String email(String valeur) {
        String propre = texte(valeur, "Email");
        if (!propre.matches("[\\w.+\\-]+@[\\w\\-]+(\\.[\\w\\-]+)+")) {
            throw new IllegalArgumentException("Invalid email address (example: name@usthb.dz).");
        }
        return propre;
    }
}
