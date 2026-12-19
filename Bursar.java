package school.admin;

import school.record.Student;

public class Bursar {
    public void viewFees(Student s) {
        System.out.println("Fees owed: " + s.getFees());
    }
}
