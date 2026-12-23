package mediatheque.model;

import java.time.LocalDate;

public class Emprunt {

    private final Adherent adherent;
    private final LocalDate dateRetourPrevue;

    public Emprunt(Adherent adherent, LocalDate dateRetourPrevue) {
        this.adherent = adherent;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }
}
