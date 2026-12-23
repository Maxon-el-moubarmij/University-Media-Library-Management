package mediatheque.service;

public enum ResultatEmprunt {

    OK("Loan recorded."),
    DOCUMENT_INTROUVABLE("No document has this code."),
    ADHERENT_INTROUVABLE("No member has this ID."),
    INDISPONIBLE("This document is already borrowed."),
    LIMITE_ATTEINTE("This member already has the maximum number of loans.");

    private final String message;

    ResultatEmprunt(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
