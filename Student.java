package school.record;

public class Student {
    public String name;
    protected String grade;
    private double fees;

    public Student(String n, String g, double f) {
        name = n;
        grade = g;
        fees = f;
    }

    public double getFees() {
        return fees;
    }

    public String getGrade() {
        return grade;
    }
}
