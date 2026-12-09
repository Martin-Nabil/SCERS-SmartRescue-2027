package scers.exception;

/** An action breaks a business rule (illegal status change, missing input, wrong role...). */
public class WorkflowException extends SCERSException {
    private static final long serialVersionUID = 1L;

    public WorkflowException(String message) {
        super(message);
    }
}
