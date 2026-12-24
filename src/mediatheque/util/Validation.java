package mediatheque.util;

public final class Validation {

    public static final int ANNEE_MIN = 1450;
    public static final int ANNEE_MAX = 2026;

    private Validation() {
    }

    public static boolean estPositif(int valeur) {
        return valeur > 0;
    }

    public static boolean estAnneeValide(int annee) {
        return annee >= ANNEE_MIN && annee <= ANNEE_MAX;
    }

    public static boolean estTexteValide(String valeur) {
        return valeur != null && !valeur.trim().isEmpty();
    }

    public static String normaliser(String valeur) {
        if (valeur == null) {
            return "";
        }
        String trimmed = valeur.trim();
        String resultat = "";
        boolean espacePrecedent = false;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c == ' ' || c == '\t') {
                if (!espacePrecedent) {
                    resultat = resultat + ' ';
                    espacePrecedent = true;
                }
            } else {
                resultat = resultat + c;
                espacePrecedent = false;
            }
        }
        return resultat;
    }

    public static boolean estEntier(String valeur) {
        if (!estTexteValide(valeur)) {
            return false;
        }
        String s = valeur.trim();
        int debut = 0;
        if (s.charAt(0) == '-') {
            if (s.length() == 1) {
                return false;
            }
            debut = 1;
        }
        if (s.length() - debut > 9) {
            return false;
        }
        for (int i = debut; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean estNomValide(String valeur) {
        if (!estTexteValide(valeur)) {
            return false;
        }
        String propre = normaliser(valeur);
        boolean contientLettre = false;
        for (int i = 0; i < propre.length(); i++) {
            char c = propre.charAt(i);
            boolean estLettre = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
            if (estLettre) {
                contientLettre = true;
            } else if (c != ' ' && c != '-' && c != '\'') {
                return false;
            }
        }
        return contientLettre;
    }

    public static boolean estEmailValide(String valeur) {
        if (!estTexteValide(valeur)) {
            return false;
        }
        String propre = valeur.trim();
        if (propre.indexOf(' ') != -1) {
            return false;
        }
        int at = propre.indexOf('@');
        if (at <= 0 || at != propre.lastIndexOf('@')) {
            return false;
        }
        int point = propre.indexOf('.', at + 2);
        return point > at + 1 && point < propre.length() - 1;
    }
}
