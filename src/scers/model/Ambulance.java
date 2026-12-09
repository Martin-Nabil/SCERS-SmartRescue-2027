package scers.model;

import scers.exception.WorkflowException;

/** An ambulance and its crew. */
public class Ambulance extends ServiceUnit {
    private AmbulanceStatus status;
    private final int crewSize;
    private String currentIncidentId;

    /** A new ambulance that is available. */
    public Ambulance(String id, String name, Location location, int crewSize) {
        this(id, name, location, crewSize, AmbulanceStatus.AVAILABLE, null);
    }

    /** Restores a stored ambulance. */
    public Ambulance(String id, String name, Location location, int crewSize, AmbulanceStatus status,
                     String currentIncidentId) {
        super(id, name, location);
        if (crewSize < 1) {
            throw new IllegalArgumentException("Crew size must be at least 1");
        }
        this.crewSize = crewSize;
        this.status = status;
        this.currentIncidentId = currentIncidentId == null || currentIncidentId.isEmpty() ? null : currentIncidentId;
    }

    /** Sends the ambulance to an incident. Only an available ambulance can be dispatched. */
    public void dispatchTo(String incidentId) throws WorkflowException {
        if (!isAvailable()) {
            throw new WorkflowException("Ambulance " + getId() + " is not available (" + status + ")");
        }
        status = AmbulanceStatus.DISPATCHED;
        currentIncidentId = incidentId;
    }

    /** Frees the ambulance after the incident. */
    public void release() {
        status = AmbulanceStatus.AVAILABLE;
        currentIncidentId = null;
    }

    public AmbulanceStatus getStatus() {
        return status;
    }

    /** Moves the ambulance through Dispatched, At scene and Transporting during a response. */
    public void setStatus(AmbulanceStatus status) {
        this.status = status;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public String getCurrentIncidentId() {
        return currentIncidentId;
    }

    @Override
    public boolean isAvailable() {
        return status == AmbulanceStatus.AVAILABLE;
    }

    @Override
    public String describeCapacity() {
        return "Crew of " + crewSize + " - " + status;
    }
}
