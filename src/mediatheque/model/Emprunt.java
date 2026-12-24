package mediatheque.model;

import java.time.LocalDate;
import java.util.Objects;

public class Emprunt {

    private final Adherent adherent;
    private final LocalDate dateRetourPrevue;

    public Emprunt(Adherent adherent, LocalDate dateRetourPrevue) {
        this.adherent = Objects.requireNonNull(adherent, "Member");
        this.dateRetourPrevue = Objects.requireNonNull(dateRetourPrevue, "Due date");
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }
}
