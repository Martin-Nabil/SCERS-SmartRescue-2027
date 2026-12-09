package scers.model;

/**
 * One hospital that can take the patients, together with how well it fits: how far it is from
 * the scene and whether it offers the wanted specialty. The ambulance team makes the final choice.
 */
public class HospitalMatch implements Comparable<HospitalMatch> {
    private final Hospital hospital;
    private final double distanceKm;
    private final boolean specialtyMatch;

    public HospitalMatch(Hospital hospital, double distanceKm, boolean specialtyMatch) {
        this.hospital = hospital;
        this.distanceKm = distanceKm;
        this.specialtyMatch = specialtyMatch;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public boolean isSpecialtyMatch() {
        return specialtyMatch;
    }

    /** Hospitals with the wanted specialty first, then nearest first. */
    @Override
    public int compareTo(HospitalMatch other) {
        if (specialtyMatch != other.specialtyMatch) {
            return specialtyMatch ? -1 : 1;
        }
        return Double.compare(distanceKm, other.distanceKm);
    }
}
