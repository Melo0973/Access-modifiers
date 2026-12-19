package school.staff;

import school.record.Student;

public class Teacher {
    public void viewStudent(Student s) {
        System.out.println("Student: " + s.name);
        System.out.println("Grade: " + s.getGrade());
    }
}
