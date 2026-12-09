package scers.model;

public enum EmergencyType {
    ROAD_ACCIDENT("Road Accident", Specialty.TRAUMA),
    FIRE("Fire", Specialty.BURNS),
    CARDIAC("Cardiac", Specialty.CARDIOLOGY),
    STROKE("Stroke", Specialty.NEUROLOGY),
    CHILD_EMERGENCY("Child Emergency", Specialty.PAEDIATRICS),
    OTHER("Other", Specialty.GENERAL);

    private final String label;
    private final Specialty likelySpecialty;

    EmergencyType(String label, Specialty likelySpecialty) {
        this.label = label;
        this.likelySpecialty = likelySpecialty;
    }

    /** The specialty most often needed for this kind of emergency (used as a default). */
    public Specialty getLikelySpecialty() {
        return likelySpecialty;
    }

    @Override
    public String toString() {
        return label;
    }
}
