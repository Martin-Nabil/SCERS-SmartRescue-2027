package scers.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import scers.exception.WorkflowException;

/** One reported emergency (incident) and its progress through the status lifecycle. */
public class Emergency implements Identifiable {
    private final String incidentId;
    private final String description;
    private final LocalDateTime reportedAt;
    private final EmergencyType type;
    private Severity severity;
    private final int numberOfPatients;
    private EmergencyStatus status;

    private final Reporter reporter;
    private final Location location;
    private String operatorId;
    private String ambulanceId;
    private String hospitalId;
    private final List<Patient> patients = new ArrayList<>();
    private final List<StatusChange> history = new ArrayList<>();

    /** A newly reported emergency: status Reported, first history entry written. */
    public Emergency(String incidentId, String description, LocalDateTime reportedAt, EmergencyType type,
                     Severity severity, int numberOfPatients, Reporter reporter, Location location) {
        this(incidentId, description, reportedAt, type, severity, numberOfPatients, EmergencyStatus.REPORTED,
                reporter, location, null, null, null, null);
        history.add(new StatusChange(EmergencyStatus.REPORTED, reportedAt, reporter.getId()));
    }

    /** Restores a stored emergency (used by the data tier). */
    public Emergency(String incidentId, String description, LocalDateTime reportedAt, EmergencyType type,
                     Severity severity, int numberOfPatients, EmergencyStatus status, Reporter reporter,
                     Location location, String operatorId, String ambulanceId, String hospitalId,
                     List<StatusChange> storedHistory) {
        if (incidentId == null || description == null || description.trim().isEmpty() || reportedAt == null
                || type == null || severity == null || status == null || reporter == null || location == null) {
            throw new IllegalArgumentException("Incomplete emergency data");
        }
        if (numberOfPatients < 0) {
            throw new IllegalArgumentException("Number of patients cannot be negative");
        }
        this.incidentId = incidentId;
        this.description = description.trim();
        this.reportedAt = reportedAt;
        this.type = type;
        this.severity = severity;
        this.numberOfPatients = numberOfPatients;
        this.status = status;
        this.reporter = reporter;
        this.location = location;
        this.operatorId = emptyToNull(operatorId);
        this.ambulanceId = emptyToNull(ambulanceId);
        this.hospitalId = emptyToNull(hospitalId);
        if (storedHistory != null) {
            history.addAll(storedHistory);
        }
    }

    private static String emptyToNull(String s) {
        return s == null || s.isEmpty() ? null : s;
    }

    @Override
    public String getId() {
        return incidentId;
    }

    /** Moves to the next status in the lifecycle and records who did it. Skipping is not allowed. */
    public void updateStatus(EmergencyStatus newStatus, String changedBy) throws WorkflowException {
        if (!status.canMoveTo(newStatus)) {
            String allowed = status.next() == null ? "none, it is already closed" : status.next().toString();
            throw new WorkflowException("Incident " + incidentId + " cannot change from " + status + " to "
                    + newStatus + ". The only allowed next status is: " + allowed);
        }
        status = newStatus;
        history.add(new StatusChange(newStatus, LocalDateTime.now().withNano(0), changedBy));
    }

    /** Operator verification (Reported -> Verified); the operator may correct the severity. */
    public void verify(String operatorId, Severity severity) throws WorkflowException {
        if (severity == null) {
            throw new WorkflowException("Severity is required to verify an emergency");
        }
        updateStatus(EmergencyStatus.VERIFIED, operatorId);
        this.operatorId = operatorId;
        this.severity = severity;
    }

    /** Records which ambulance attends. Only a Verified emergency without an ambulance can get one. */
    public void assignAmbulance(String ambulanceId) throws WorkflowException {
        if (status != EmergencyStatus.VERIFIED) {
            throw new WorkflowException("An ambulance can only be assigned to a Verified incident (this one is "
                    + status + ")");
        }
        if (this.ambulanceId != null) {
            throw new WorkflowException("Incident " + incidentId + " already has ambulance " + this.ambulanceId);
        }
        this.ambulanceId = ambulanceId;
    }

    /** Records the hospital chosen by the ambulance team (only while On Scene). */
    public void assignHospital(String hospitalId) throws WorkflowException {
        if (status != EmergencyStatus.ON_SCENE) {
            throw new WorkflowException("A hospital can only be chosen while the team is On Scene (status is "
                    + status + ")");
        }
        this.hospitalId = hospitalId;
    }

    public void addPatient(Patient patient) {
        if (!incidentId.equals(patient.getIncidentId())) {
            throw new IllegalArgumentException("Patient belongs to incident " + patient.getIncidentId());
        }
        patients.add(patient);
    }

    public List<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    /** True until the emergency is Resolved. */
    public boolean isActive() {
        return status.compareTo(EmergencyStatus.RESOLVED) < 0;
    }

    public List<StatusChange> getHistory() {
        return new ArrayList<>(history);
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public EmergencyType getType() {
        return type;
    }

    public Severity getSeverity() {
        return severity;
    }

    public int getNumberOfPatients() {
        return numberOfPatients;
    }

    public EmergencyStatus getStatus() {
        return status;
    }

    public Reporter getReporter() {
        return reporter;
    }

    public Location getLocation() {
        return location;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public String getAmbulanceId() {
        return ambulanceId;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    @Override
    public String toString() {
        return incidentId + " - " + type + " at " + location + " [" + status + "]";
    }
}
