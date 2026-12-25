package mediatheque.model;

public class Emprunt {

    private final Adherent adherent;
    private final int dureeJours;

    public Emprunt(Adherent adherent, int dureeJours) {
        this.adherent = adherent;
        this.dureeJours = dureeJours;
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public int getDureeJours() {
        return dureeJours;
    }
}
