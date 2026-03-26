

public class Patient {
    public int patientId;
    public String patientName;
    public int age;
    public String gender;
    public String contactNumber;
    public String guardianName;
    public String address;

    public Patient() {}
    public Patient(int id, String name, int age, String gender, String contact, String guardian, String addr) {
        this.patientId = id; this.patientName = name; this.age = age; this.gender = gender;
        this.contactNumber = contact; this.guardianName = guardian; this.address = addr;
    }
}
