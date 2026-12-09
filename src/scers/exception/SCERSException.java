package scers.exception;

/**
 * Base checked exception for every expected failure in SCERS (broken business rule,
 * missing record, file problem). The GUI catches this one type and shows the message.
 */
public class SCERSException extends Exception {
    private static final long serialVersionUID = 1L;

    public SCERSException(String message) {
        super(message);
    }

    public SCERSException(String message, Throwable cause) {
        super(message, cause);
    }
}
