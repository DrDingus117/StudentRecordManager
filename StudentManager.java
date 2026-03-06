import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add Student (Prevents duplicate IDs)
    public boolean addStudent(Student student) {
        if (searchById(student.getId()) != null) {
            return false; // Duplicate ID
        }
        students.add(student);
        return true;
    }

    // Remove Student by ID
    public boolean removeStudent(int id) {
        Student student = searchById(id);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    // Search Student by ID
    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Display All Students
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Sort by GPA (Descending)
    public void sortByGpa() {
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getGpa(), s1.getGpa());
            }
        });
    }

    // Recursive Method: Count students above GPA threshold
    public int countAboveGpa(double threshold) {
        return countAboveGpaHelper(threshold, 0);
    }

    private int countAboveGpaHelper(double threshold, int index) {
        if (index >= students.size()) {
            return 0; // Base case
        }

        int count = 0;
        if (students.get(index).getGpa() > threshold) {
            count = 1;
        }

        return count + countAboveGpaHelper(threshold, index + 1);
    }
}