package scers.model;

import scers.exception.WorkflowException;

/** An injured person attended by an ambulance team, tracked from the scene to the hospital. */
public class Patient implements Identifiable {
    private final String patientId;
    private final String name;
    private final int approxAge;
    private final Severity condition;
    private PatientStatus status;
    private final String incidentId;
    private String ambulanceId;
    private String hospitalId;

    /** A newly registered patient, still at the scene. */
    public Patient(String patientId, String name, int approxAge, Severity condition, String incidentId,
                   String ambulanceId) {
        this(patientId, name, approxAge, condition, PatientStatus.AT_SCENE, incidentId, ambulanceId, null);
    }

    /** Restores a stored patient. */
    public Patient(String patientId, String name, int approxAge, Severity condition, PatientStatus status,
                   String incidentId, String ambulanceId, String hospitalId) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (approxAge < 0 || approxAge > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        this.patientId = patientId;
        this.name = name.trim();
        this.approxAge = approxAge;
        this.condition = condition;
        this.status = status;
        this.incidentId = incidentId;
        this.ambulanceId = ambulanceId == null || ambulanceId.isEmpty() ? null : ambulanceId;
        this.hospitalId = hospitalId == null || hospitalId.isEmpty() ? null : hospitalId;
    }

    @Override
    public String getId() {
        return patientId;
    }

    /** At scene -> In transit, when the ambulance leaves for the hospital. */
    public void markInTransit(String ambulanceId) throws WorkflowException {
        if (status != PatientStatus.AT_SCENE) {
            throw new WorkflowException("Patient " + patientId + " is already " + status);
        }
        this.ambulanceId = ambulanceId;
        status = PatientStatus.IN_TRANSIT;
    }

    /** In transit -> Admitted, when the patient is handed over at the hospital. */
    public void admitTo(String hospitalId) throws WorkflowException {
        if (status != PatientStatus.IN_TRANSIT) {
            throw new WorkflowException("Patient " + patientId + " is not in transit (" + status + ")");
        }
        this.hospitalId = hospitalId;
        status = PatientStatus.ADMITTED;
    }

    public String getName() {
        return name;
    }

    public int getApproxAge() {
        return approxAge;
    }

    public Severity getCondition() {
        return condition;
    }

    public PatientStatus getStatus() {
        return status;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public String getAmbulanceId() {
        return ambulanceId;
    }

    public String getHospitalId() {
        return hospitalId;
    }
}
