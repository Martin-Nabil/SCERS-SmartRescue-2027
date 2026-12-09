package scers.model;

import java.time.LocalDateTime;

/** One entry in an emergency's status history: which status, when, and who changed it. */
public class StatusChange {
    private final EmergencyStatus status;
    private final LocalDateTime timestamp;
    private final String changedBy;

    public StatusChange(EmergencyStatus status, LocalDateTime timestamp, String changedBy) {
        this.status = status;
        this.timestamp = timestamp;
        this.changedBy = changedBy;
    }

    public EmergencyStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getChangedBy() {
        return changedBy;
    }
}
