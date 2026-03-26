

import java.sql.Date;

public class Visits {
    public int visitId;
    public int patientId;
    public int centreId;
    public Date dateOfVisit;

    public Visits() {}
    public Visits(int vid, int pid, int cid, Date date) {
        this.visitId = vid; this.patientId = pid; this.centreId = cid; this.dateOfVisit = date;
    }
}
