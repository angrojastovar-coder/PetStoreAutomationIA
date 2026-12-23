package org.example.data;

/** The account of one scenario. Turns the values between brackets in the tables into real data. */
public class ScenarioAccount {

    private final AccountLog log;
    private Account account;
    private boolean submitted;
    private boolean signInAttempted;
    private boolean confirmed;

    public ScenarioAccount(AccountLog log) {
        this.log = log;
    }

    /** Value to type in a field of the registration form. */
    public String registrationValue(String field, String written) {
        if (!isDescription(written)) {
            return written;
        }
        if (account == null) {
            account = AccountGenerator.newAccount(log::contains);
        }
        return switch (field + "=" + written) {
            case "User ID=[aleatorio]" -> account.userId();
            case "New password=[aleatoria]", "Repeat password=[igual a New password]" -> account.password();
            case "Email=[aleatorio]" -> account.email();
            default -> throw unknown(field, written);
        };
    }

    /** Value to type in a field of the Sign In form. */
    public String signInValue(String field, String written) {
        if (!isDescription(written)) {
            return written;
        }
        if (account == null) {
            throw new IllegalStateException("El escenario inicia sesión sin haber generado antes una cuenta");
        }
        return switch (field + "=" + written) {
            case "Username=[User ID del registro]" -> account.userId();
            case "Password=[New password del registro]" -> account.password();
            default -> throw unknown(field, written);
        };
    }

    public void registrationSubmitted() {
        submitted = account != null;
    }

    public void signInSubmitted() {
        signInAttempted = submitted;
    }

    /** The store shows the user as signed in, so the account exists. */
    public void signedIn() {
        confirmed = signInAttempted;
    }

    /** Adds the account to the log. Data that never reached the store is not saved. */
    public void save(String testCase, boolean passed) {
        if (!submitted) {
            return;
        }
        String created = confirmed ? "Sí" : signInAttempted ? "No" : "Sin confirmar";
        log.add(testCase, account, created, passed ? "Pasó" : "Falló");
    }

    private static boolean isDescription(String written) {
        return written != null && written.startsWith("[") && written.endsWith("]");
    }

    private static IllegalArgumentException unknown(String field, String written) {
        return new IllegalArgumentException("Dato todavía no automatizado para " + field + ": " + written);
    }
}
