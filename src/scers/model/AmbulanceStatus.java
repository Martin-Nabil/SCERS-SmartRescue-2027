package scers.model;

public enum AmbulanceStatus {
    AVAILABLE("Available"),
    DISPATCHED("Dispatched"),
    AT_SCENE("At scene"),
    TRANSPORTING("Transporting"),
    OUT_OF_SERVICE("Out of service");

    private final String label;

    AmbulanceStatus(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
