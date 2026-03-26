

import java.sql.Date;

public class Vaccine {
    public int vaccineId;
    public String vaccineName;
    public int doseNumber;
    public double cost;
    public Date vaccineExpiryDate;

    public Vaccine() {}
    public Vaccine(int id, String name, int dose, double cost, Date expiry) {
        this.vaccineId = id; this.vaccineName = name; this.doseNumber = dose;
        this.cost = cost; this.vaccineExpiryDate = expiry;
    }
}
