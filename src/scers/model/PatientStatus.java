package scers.model;

public enum PatientStatus {
    AT_SCENE("At scene"),
    IN_TRANSIT("In transit"),
    ADMITTED("Admitted");

    private final String label;

    PatientStatus(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
