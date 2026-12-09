package scers.model;

/** Anything that has a unique ID (people, service units, emergencies, patients). */
public interface Identifiable {
    String getId();
}
