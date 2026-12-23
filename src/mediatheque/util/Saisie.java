package mediatheque.util;

import java.util.Scanner;
import java.util.function.Function;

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

    public <T> T lire(String invite, Function<String, T> convertisseur) {
        while (true) {
            String valeur = ligne(invite);
            try {
                return convertisseur.apply(valeur);
            } catch (NumberFormatException e) {
                System.out.println("  ! Please enter a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }
    }

    public int entierPositif(String invite, String champ) {
        return lire(invite, v -> Validation.positif(Integer.parseInt(v), champ));
    }

    public int annee(String invite) {
        return lire(invite, v -> Validation.annee(Integer.parseInt(v)));
    }

    public String texte(String invite, String champ) {
        return lire(invite, v -> Validation.texte(v, champ));
    }
}
