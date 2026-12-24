package mediatheque.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import mediatheque.model.Adherent;
import mediatheque.model.Empruntable;

/*
 * Part II (questions 3-4) and Part VIII (questions 3-4)
 * class AutreRegle extends RegleEmprunt { }
 * javac reports "cannot inherit from final RegleEmprunt". The final modifier
 * prevents a subclass from hiding the static checks behind different rules.
 * javac also reports that the constructor is private. The static final int
 * constants fix the duration and loan limit for all calls to this class.
 */
public final class RegleEmprunt {

    public static final int DUREE_MAX_EMPRUNT = 14;
    public static final int NB_MAX_EMPRUNTS = 3;

    private RegleEmprunt() {
    }

    public static boolean peutEtreEmprunte(Empruntable objet) {
        return objet != null && objet.estDisponible();
    }

    public static ResultatEmprunt verifier(Empruntable document, Adherent adherent, int empruntsEnCours) {
        if (document == null) {
            return ResultatEmprunt.DOCUMENT_INTROUVABLE;
        }
        if (adherent == null) {
            return ResultatEmprunt.ADHERENT_INTROUVABLE;
        }
        if (!peutEtreEmprunte(document)) {
            return ResultatEmprunt.INDISPONIBLE;
        }
        if (empruntsEnCours >= NB_MAX_EMPRUNTS) {
            return ResultatEmprunt.LIMITE_ATTEINTE;
        }
        return ResultatEmprunt.OK;
    }

    public static LocalDate dateRetourPrevue(LocalDate dateEmprunt) {
        return dateEmprunt.plusDays(DUREE_MAX_EMPRUNT);
    }

    public static long joursDeRetard(LocalDate prevue, LocalDate retour) {
        return Math.max(0, ChronoUnit.DAYS.between(prevue, retour));
    }
}
