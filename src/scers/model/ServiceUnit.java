package scers.model;

/**
 * Common parent of Ambulance and Hospital: both have an ID, a name, a location, can be
 * "available" and can describe their capacity. Holding this once removes duplicated code.
 */
public abstract class ServiceUnit implements Identifiable {
    private final String id;
    private final String name;
    private final Location location;

    protected ServiceUnit(String id, String name, Location location) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty() || location == null) {
            throw new IllegalArgumentException("ID, name and location are required");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.location = location;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    /** Distance in km from this unit to a target place. */
    public double distanceTo(Location target) {
        return location.distanceTo(target);
    }

    public abstract boolean isAvailable();

    public abstract String describeCapacity();

    @Override
    public String toString() {
        return name + " [" + id + "]";
    }
}
