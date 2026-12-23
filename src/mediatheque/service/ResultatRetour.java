package mediatheque.service;

public class ResultatRetour {

    private final boolean succes;
    private final String message;

    public ResultatRetour(boolean succes, String message) {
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
