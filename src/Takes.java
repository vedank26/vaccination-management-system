

import java.sql.Date;

public class Takes {
    public int takeId;
    public int patientId;
    public int vaccineId;
    public Date dateOfVaccination;

    public Takes() {}
    public Takes(int tid, int pid, int vid, Date date) {
        this.takeId = tid; this.patientId = pid; this.vaccineId = vid; this.dateOfVaccination = date;
    }
}
