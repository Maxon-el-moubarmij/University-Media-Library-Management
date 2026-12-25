package mediatheque.service;

public class ResultatEmprunt {

    public static final ResultatEmprunt OK = new ResultatEmprunt(true, "Loan recorded.");
    public static final ResultatEmprunt DOCUMENT_INTROUVABLE = new ResultatEmprunt(false, "No document has this code.");
    public static final ResultatEmprunt ADHERENT_INTROUVABLE = new ResultatEmprunt(false, "No member has this ID.");
    public static final ResultatEmprunt INDISPONIBLE = new ResultatEmprunt(false, "This document is already borrowed.");
    public static final ResultatEmprunt LIMITE_ATTEINTE = new ResultatEmprunt(false, "This member already has the maximum number of loans.");

    private final boolean succes;
    private final String message;

    private ResultatEmprunt(boolean succes, String message) {
        this.succes = succes;
        this.message = message;
    }

    public boolean isSucces() {
        return succes;
    }

    public String getMessage() {
        return message;
    }
}
