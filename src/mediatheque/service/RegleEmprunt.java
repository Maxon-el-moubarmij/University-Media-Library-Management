package mediatheque.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import mediatheque.model.Adherent;
import mediatheque.model.Empruntable;

/*
 * Q (Part II / VIII) Inheriting from RegleEmprunt, e.g. class X extends RegleEmprunt:
 * compile error "cannot inherit from final RegleEmprunt".
 *
 * Benefit of final here: no subclass can weaken or replace the borrowing rules,
 * so every part of the program applies exactly the same conditions.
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
