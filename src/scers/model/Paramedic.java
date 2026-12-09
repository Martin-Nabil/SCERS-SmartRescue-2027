package scers.model;

/** A member of an ambulance team; works from one ambulance. */
public class Paramedic extends Person {
    private final String ambulanceId;

    public Paramedic(String id, String name, String phone, String ambulanceId) {
        super(id, name, phone);
        this.ambulanceId = ambulanceId == null ? "" : ambulanceId.trim();
    }

    public String getAmbulanceId() {
        return ambulanceId;
    }

    @Override
    public String getRole() {
        return "Paramedic";
    }
}
