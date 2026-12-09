package scers.exception;

/** A data-tier problem: a CSV file cannot be read, written or parsed. */
public class PersistenceException extends SCERSException {
    private static final long serialVersionUID = 1L;

    public PersistenceException(String message) {
        super(message);
    }

    public PersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
