import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentDialog extends JDialog {
    private JTextField idField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField dobField;
    private JTextField courseField;
    private JTextField emailField;
    private JButton saveButton;
    private JButton cancelButton;

    private boolean succeeded;
    private Student student;
    private boolean isEditMode;

    public StudentDialog(Frame owner, Student student) {
        super(owner, student == null ? "Add Student" : "Edit Student", true);
        this.student = student;
        this.isEditMode = (student != null);
        this.succeeded = false;

        initComponents(owner);
        if (isEditMode) {
            populateFields();
            idField.setEditable(false); // ID cannot be changed in edit mode
        }

        // ... (rest of constructor logic if any needed re-stating, but simpler to just
        // target the specific lines if possible)
        // Actually, to avoid re-writing the whole big block, I'll just change the
        // Constructor signature and the setLocationRelativeTo call.
        // But ReplaceFileContent requires a contiguous block. I'll replace the
        // constructor start and the end where it is used.
        // Wait, the constructor starts at line 19 and ends at 144. It is long.
        // 'parent' is used in super() call (line 20) and setLocationRelativeTo (line
        // 143).
        // I should use MultiReplaceFileContent since they are far apart?
        // Or just rename it in the whole file if it's small enough? 150 lines is okay
        // for view_file but replace might be better with chunks.
        // I will use replace_file_content for the whole constructor or MultiReplace.
        // Let's use MultiReplaceFileContent.
    }

    private void initComponents(Frame owner) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints cs = new GridBagConstraints();
        cs.fill = GridBagConstraints.HORIZONTAL;

        // ID
        cs.gridx = 0;
        cs.gridy = 0;
        cs.gridwidth = 1;
        panel.add(new JLabel("Student ID: "), cs);
        idField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 0;
        cs.gridwidth = 2;
        panel.add(idField, cs);

        // First Name
        cs.gridx = 0;
        cs.gridy = 1;
        cs.gridwidth = 1;
        panel.add(new JLabel("First Name: "), cs);
        firstNameField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 1;
        cs.gridwidth = 2;
        panel.add(firstNameField, cs);

        // Last Name
        cs.gridx = 0;
        cs.gridy = 2;
        cs.gridwidth = 1;
        panel.add(new JLabel("Last Name: "), cs);
        lastNameField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 2;
        cs.gridwidth = 2;
        panel.add(lastNameField, cs);

        // DOB
        cs.gridx = 0;
        cs.gridy = 3;
        cs.gridwidth = 1;
        panel.add(new JLabel("DOB (YYYY-MM-DD): "), cs);
        dobField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 3;
        cs.gridwidth = 2;
        panel.add(dobField, cs);

        // Course
        cs.gridx = 0;
        cs.gridy = 4;
        cs.gridwidth = 1;
        panel.add(new JLabel("Course: "), cs);
        courseField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 4;
        cs.gridwidth = 2;
        panel.add(courseField, cs);

        // Email
        cs.gridx = 0;
        cs.gridy = 5;
        cs.gridwidth = 1;
        panel.add(new JLabel("Email: "), cs);
        emailField = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 5;
        cs.gridwidth = 2;
        panel.add(emailField, cs);

        // Buttons
        saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateInput()) {
                    if (!isEditMode) {
                        student = new Student(
                                idField.getText(),
                                firstNameField.getText(),
                                lastNameField.getText(),
                                dobField.getText(),
                                courseField.getText(),
                                emailField.getText());
                    } else {
                        student.setFirstName(firstNameField.getText());
                        student.setLastName(lastNameField.getText());
                        student.setDob(dobField.getText());
                        student.setCourse(courseField.getText());
                        student.setEmail(emailField.getText());
                    }
                    succeeded = true;
                    dispose();
                }
            }
        });

        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel bp = new JPanel();
        bp.add(saveButton);
        bp.add(cancelButton);

        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(bp, BorderLayout.PAGE_END);

        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void populateFields() {
        idField.setText(student.getId());
        firstNameField.setText(student.getFirstName());
        lastNameField.setText(student.getLastName());
        dobField.setText(student.getDob());
        courseField.setText(student.getCourse());
        emailField.setText(student.getEmail());
    }

    private boolean validateInput() {
        if (idField.getText().trim().isEmpty() ||
                firstNameField.getText().trim().isEmpty() ||
                lastNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID, First Name, and Last Name are required.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public boolean isSucceeded() {
        return succeeded;
    }

    public Student getStudent() {
        return student;
    }
}
