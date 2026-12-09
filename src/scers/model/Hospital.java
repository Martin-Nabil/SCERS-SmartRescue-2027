package scers.model;

import java.util.EnumSet;
import java.util.Set;

import scers.exception.WorkflowException;

/** A hospital and the information it publishes: beds, emergency capacity, specialties. */
public class Hospital extends ServiceUnit {
    private int availableBeds;
    private int emergencyCapacity;
    private int currentEmergencyPatients;
    private final EnumSet<Specialty> specialties = EnumSet.noneOf(Specialty.class);

    public Hospital(String id, String name, Location location, int availableBeds, int emergencyCapacity,
                    int currentEmergencyPatients, Set<Specialty> specialties) {
        super(id, name, location);
        if (specialties == null || specialties.isEmpty()) {
            throw new IllegalArgumentException("A hospital must offer at least one specialty");
        }
        checkFigures(availableBeds, emergencyCapacity, currentEmergencyPatients);
        this.availableBeds = availableBeds;
        this.emergencyCapacity = emergencyCapacity;
        this.currentEmergencyPatients = currentEmergencyPatients;
        this.specialties.addAll(specialties);
    }

    private static void checkFigures(int beds, int capacity, int current) {
        if (beds < 0 || capacity < 0 || current < 0) {
            throw new IllegalArgumentException("Beds and capacity cannot be negative");
        }
        if (current > capacity) {
            throw new IllegalArgumentException("Current emergency patients cannot exceed emergency capacity");
        }
    }

    /**
     * True when the hospital has enough free beds for all the patients and enough emergency
     * capacity left to take them.
     */
    public boolean canAccept(int patients) {
        return patients > 0 && availableBeds >= patients
                && currentEmergencyPatients + patients <= emergencyCapacity;
    }

    public boolean hasSpecialty(Specialty specialty) {
        return specialty != null && specialties.contains(specialty);
    }

    /** Records the arrival of patients: uses beds and emergency capacity. */
    public void admitPatients(int patients) throws WorkflowException {
        if (!canAccept(patients)) {
            throw new WorkflowException(getName() + " cannot accept " + patients
                    + " patient(s): not enough free beds or emergency capacity");
        }
        availableBeds -= patients;
        currentEmergencyPatients += patients;
    }

    /** Hospital staff publish new figures. */
    public void updateAvailability(int beds, int capacity, int current) throws WorkflowException {
        try {
            checkFigures(beds, capacity, current);
        } catch (IllegalArgumentException e) {
            throw new WorkflowException(e.getMessage());
        }
        availableBeds = beds;
        emergencyCapacity = capacity;
        currentEmergencyPatients = current;
    }

    public void setSpecialties(Set<Specialty> newSpecialties) throws WorkflowException {
        if (newSpecialties == null || newSpecialties.isEmpty()) {
            throw new WorkflowException("A hospital must offer at least one specialty");
        }
        specialties.clear();
        specialties.addAll(newSpecialties);
    }

    public Set<Specialty> getSpecialties() {
        return EnumSet.copyOf(specialties);
    }

    public int getAvailableBeds() {
        return availableBeds;
    }

    public int getEmergencyCapacity() {
        return emergencyCapacity;
    }

    public int getCurrentEmergencyPatients() {
        return currentEmergencyPatients;
    }

    @Override
    public boolean isAvailable() {
        return availableBeds > 0 && currentEmergencyPatients < emergencyCapacity;
    }

    @Override
    public String describeCapacity() {
        return availableBeds + " free beds, " + currentEmergencyPatients + "/" + emergencyCapacity
                + " emergency places used";
    }
}
