package scers.model;

/** Common parent of everyone who appears in the system (reporters, operators, paramedics). */
public abstract class Person implements Identifiable {
    private final String id;
    private final String name;
    private final String phone;

    protected Person(String id, String name, String phone) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID is required");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.phone = phone == null ? "" : phone.trim();
    }

    /** Role label such as "Reporter" or "Emergency Operator". */
    public abstract String getRole();

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return name + " (" + getRole() + ", " + id + ")";
    }
}
