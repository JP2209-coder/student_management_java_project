import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentManager {
    private List<Student> students;
    private final String filename = "students.dat";

    public StudentManager() {
        this.students = new ArrayList<>();
        loadStudents();
    }

    // Create
    public boolean addStudent(Student student) {
        if (getStudentById(student.getId()) != null) {
            return false; // ID already exists
        }
        students.add(student);
        saveStudents();
        return true;
    }

    // Read
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public List<Student> searchStudents(String query) {
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getId().toLowerCase().contains(lowerQuery) ||
                        s.getFirstName().toLowerCase().contains(lowerQuery) ||
                        s.getLastName().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    // Update
    public boolean updateStudent(Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(updatedStudent.getId())) {
                students.set(i, updatedStudent);
                saveStudents();
                return true;
            }
        }
        return false;
    }

    // Delete
    public boolean deleteStudent(String id) {
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (removed) {
            saveStudents();
        }
        return removed;
    }

    // Persistence
    private void saveStudents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadStudents() {
        File file = new File(filename);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            students = (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
            students = new ArrayList<>(); // Fallback to empty list
        }
    }
}
