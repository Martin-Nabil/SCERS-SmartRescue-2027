package scers.model;

/** The six statuses of the emergency lifecycle, in the order given by the assignment. */
public enum EmergencyStatus {
    REPORTED("Reported"),
    VERIFIED("Verified"),
    RESPONDING("Responding"),
    ON_SCENE("On Scene"),
    RESOLVED("Resolved"),
    CLOSED("Closed");

    private final String label;

    EmergencyStatus(String label) {
        this.label = label;
    }

    /** The only status that may follow this one, or null after Closed. */
    public EmergencyStatus next() {
        EmergencyStatus[] all = values();
        return ordinal() + 1 < all.length ? all[ordinal() + 1] : null;
    }

    /** True only for the very next status: nothing may be skipped or reversed. */
    public boolean canMoveTo(EmergencyStatus target) {
        return target != null && target == next();
    }

    @Override
    public String toString() {
        return label;
    }
}
