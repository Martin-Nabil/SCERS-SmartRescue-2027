package scers.exception;

/** An emergency, ambulance, hospital or person with the given ID does not exist. */
public class NotFoundException extends SCERSException {
    private static final long serialVersionUID = 1L;

    public NotFoundException(String message) {
        super(message);
    }
}
