import java.io.File;

public class Main {

    public static void main(String[] args) {

        try {

            // Create folders automatically
            new File("data").mkdir();
            new File("backup").mkdir();

            StudentManager sm =
                    new StudentManager();

            // Add students
            sm.addStudent(
                    new Student(
                            101,
                            "John",
                            "IT",
                            3.8));

            sm.addStudent(
                    new Student(
                            102,
                            "Sara",
                            "CS",
                            3.5));

            // Display
            sm.displayAll();

            // Search
            System.out.println(
                    sm.searchStudent(101));

            // Update
            sm.updateStudent(
                    101,
                    "John Smith",
                    "IT",
                    3.9);

            // Delete
            sm.deleteStudent(102);

            // Save files
            sm.saveText(
                    "data/students.txt");

            sm.saveBinary(
                    "data/students.dat");

            sm.saveObject(
                    "data/students.ser");

            // Report
            sm.report();

            // File properties
            sm.fileInfo(
                    "data/students.txt");

            // Backup
            sm.backup(
                    "data/students.dat",
                    "backup/students_backup.dat");

        }

        catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}