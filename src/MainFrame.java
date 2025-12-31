import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainFrame extends JFrame {
    private StudentManager studentManager;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public MainFrame() {
        super("Student Management System");
        studentManager = new StudentManager();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        initComponents();
        initMenu();
        refreshTable(studentManager.getAllStudents());
    }

    private void initComponents() {
        // Top Panel - Search
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search: "));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> {
            String query = searchField.getText();
            List<Student> results = studentManager.searchStudents(query);
            refreshTable(results);
        });
        JButton clearSearchButton = new JButton("Clear");
        clearSearchButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(studentManager.getAllStudents());
        });

        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(clearSearchButton);

        // Center Panel - Table
        String[] columnNames = { "ID", "First Name", "Last Name", "DOB", "Course", "Email" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        // Bottom Panel - Buttons
        JPanel bottomPanel = new JPanel();
        JButton addButton = new JButton("Add New Student");
        JButton editButton = new JButton("Edit Student");
        JButton deleteButton = new JButton("Delete Student");

        addButton.addActionListener(e -> showAddStudentDialog());
        editButton.addActionListener(e -> showEditStudentDialog());
        deleteButton.addActionListener(e -> deleteSelectedStudent());

        bottomPanel.add(addButton);
        bottomPanel.add(editButton);
        bottomPanel.add(deleteButton);

        // Main Layout
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(topPanel, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);
    }

    private void refreshTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[] {
                    s.getId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getDob(),
                    s.getCourse(),
                    s.getEmail()
            });
        }
    }

    private void showAddStudentDialog() {
        StudentDialog dialog = new StudentDialog(this, null);
        dialog.setVisible(true);

        if (dialog.isSucceeded()) {
            Student newStudent = dialog.getStudent();
            if (studentManager.addStudent(newStudent)) {
                refreshTable(studentManager.getAllStudents());
            } else {
                JOptionPane.showMessageDialog(this, "Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showEditStudentDialog() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to edit.", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 0);
        Student student = studentManager.getStudentById(id);

        if (student != null) {
            StudentDialog dialog = new StudentDialog(this, student);
            dialog.setVisible(true);

            if (dialog.isSucceeded()) {
                studentManager.updateStudent(dialog.getStudent());
                refreshTable(studentManager.getAllStudents());
            }
        }
    }

    private void deleteSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete student " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            studentManager.deleteStudent(id);
            refreshTable(studentManager.getAllStudents());
        }
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // Student Menu
        JMenu studentMenu = new JMenu("Student");
        JMenuItem addItem = new JMenuItem("Add Student");
        addItem.addActionListener(e -> showAddStudentDialog());
        studentMenu.add(addItem);

        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
