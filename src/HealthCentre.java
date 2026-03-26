

public class HealthCentre {
    public int centreId;
    public String centreName;
    public String centreAddress;
    public String contactNumber;

    public HealthCentre() {}
    public HealthCentre(int id, String name, String addr, String contact) {
        this.centreId = id; this.centreName = name; this.centreAddress = addr; this.contactNumber = contact;
    }
}
