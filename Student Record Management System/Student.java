import java.io.Serializable;

public class Student implements Serializable {

    int id;
    String name;
    String department;
    double gpa;

    public Student(int id, String name,
                   String department, double gpa) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    public String toString() {
        return id + " | " + name + " | "
                + department + " | GPA: " + gpa;
    }
}