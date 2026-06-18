import java.io.*;
import java.util.*;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    // Add
    public void addStudent(Student s) {
        students.add(s);
    }

    // Search
    public Student searchStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }

        return null;
    }

    // Update
    public void updateStudent(int id,
                              String name,
                              String dept,
                              double gpa) {

        Student s = searchStudent(id);

        if (s != null) {
            s.name = name;
            s.department = dept;
            s.gpa = gpa;
        }
    }

    // Delete
    public void deleteStudent(int id) {

        Student s = searchStudent(id);

        if (s != null) {
            students.remove(s);
        }
    }

    // Display
    public void displayAll() {

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // TEXT FILE
    public void saveText(String fileName)
            throws Exception {

        PrintWriter pw =
                new PrintWriter(fileName);

        for (Student s : students) {

            pw.println(s.id + "," +
                    s.name + "," +
                    s.department + "," +
                    s.gpa);
        }

        pw.close();
    }

    // BINARY FILE
    public void saveBinary(String fileName)
            throws Exception {

        DataOutputStream dos =
                new DataOutputStream(
                        new FileOutputStream(fileName));

        for (Student s : students) {

            dos.writeInt(s.id);
            dos.writeUTF(s.name);
            dos.writeUTF(s.department);
            dos.writeDouble(s.gpa);
        }

        dos.close();
    }

    // SERIALIZATION
    public void saveObject(String fileName)
            throws Exception {

        ObjectOutputStream out =
                new ObjectOutputStream(
                        new FileOutputStream(fileName));

        out.writeObject(students);

        out.close();
    }

    // REPORT
    public void report() {

        if (students.size() == 0)
            return;

        double total = 0;

        double highest = students.get(0).gpa;
        double lowest = students.get(0).gpa;

        for (Student s : students) {

            total += s.gpa;

            if (s.gpa > highest)
                highest = s.gpa;

            if (s.gpa < lowest)
                lowest = s.gpa;
        }

        System.out.println("Total Students: "
                + students.size());

        System.out.println("Highest GPA: "
                + highest);

        System.out.println("Lowest GPA: "
                + lowest);

        System.out.println("Average GPA: "
                + (total / students.size()));
    }

    // FILE INFO
    public void fileInfo(String fileName) {

        File f = new File(fileName);

        System.out.println("Name: "
                + f.getName());

        System.out.println("Path: "
                + f.getAbsolutePath());

        System.out.println("Size: "
                + f.length());

        System.out.println("Last Modified: "
                + new Date(f.lastModified()));
    }

    // BACKUP
    public void backup(String source,
                       String destination)
            throws Exception {

        BufferedInputStream in =
                new BufferedInputStream(
                        new FileInputStream(source));

        BufferedOutputStream out =
                new BufferedOutputStream(
                        new FileOutputStream(destination));

        int data;

        while ((data = in.read()) != -1) {
            out.write(data);
        }

        in.close();
        out.close();
    }
}