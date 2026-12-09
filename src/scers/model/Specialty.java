package scers.model;

/** Medical specialties a hospital can offer. */
public enum Specialty {
    GENERAL("General"),
    TRAUMA("Trauma"),
    BURNS("Burns"),
    CARDIOLOGY("Cardiology"),
    NEUROLOGY("Neurology"),
    PAEDIATRICS("Paediatrics"),
    ORTHOPAEDICS("Orthopaedics");

    private final String label;

    Specialty(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
