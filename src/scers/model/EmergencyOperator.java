package scers.model;

/** Staff member who reviews and verifies reports and closes resolved ones (Sarah). */
public class EmergencyOperator extends Person {
    private final String staffNumber;

    public EmergencyOperator(String id, String name, String phone, String staffNumber) {
        super(id, name, phone);
        this.staffNumber = staffNumber == null ? "" : staffNumber.trim();
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    @Override
    public String getRole() {
        return "Emergency Operator";
    }
}
