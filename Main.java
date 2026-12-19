import school.record.Student;
import school.staff.Teacher;
import school.admin.Bursar;

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Amina", "Grade 8", 350000);
        Teacher t = new Teacher();
        Bursar b = new Bursar();

        t.viewStudent(s);
        b.viewFees(s);
    }
}
