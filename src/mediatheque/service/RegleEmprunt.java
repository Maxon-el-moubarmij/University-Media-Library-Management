package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Empruntable;

/*
partie 2 question 4 (2eme)
when i tried to create a subclass of RegleEmprunt two erors were reported:
1. Error: cannot inherit from final RegleEmprunt
2. Error: The type testHeritage cannot subclass the final class RegleEmprunt
we cocnlude that creating a subclass of  a final class is not allowed in java and the final keyword is used to prevent inheritance of a class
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

    public static int joursDeRetard(int joursEmprunt) {
        if (joursEmprunt > DUREE_MAX_EMPRUNT) {
            return joursEmprunt - DUREE_MAX_EMPRUNT;
        }
        return 0;
    }
}
