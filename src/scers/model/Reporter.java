package scers.model;

/** A member of the public who reports an emergency (Adam in the scenario). */
public class Reporter extends Person {

    public Reporter(String id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    public String getRole() {
        return "Reporter";
    }
}
