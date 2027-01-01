import javax.swing.*;
import java.awt.*;

public class StudentGradeCalculatorGUI extends JFrame {

    private JTextField nameField;
    private JTextField[] marksFields;

    public StudentGradeCalculatorGUI() {

        setTitle("Student Grade Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 240, 255));
        mainPanel.setLayout(new GridLayout(0, 1, 10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JLabel title = new JLabel(
            "Student Grade Calculator", JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(100, 60, 160));

        mainPanel.add(title);

        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField();
        styleField(nameField);

        mainPanel.add(nameLabel);
        mainPanel.add(nameField);

        marksFields = new JTextField[5];

        for (int i = 0; i < 5; i++) {
            JLabel label = new JLabel("Subject " + (i + 1) + " Marks:");
            marksFields[i] = new JTextField();
            styleField(marksFields[i]);

            mainPanel.add(label);
            mainPanel.add(marksFields[i]);
        }

        JButton calculateButton = new JButton("Calculate Grade");
        calculateButton.setBackground(new Color(120, 80, 190));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFont(new Font("Arial", Font.BOLD, 16));
        calculateButton.setFocusPainted(false);

        JButton resetButton = new JButton("Reset");
        resetButton.setBackground(new Color(220, 210, 240));
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));

        mainPanel.add(calculateButton);
        mainPanel.add(resetButton);

        calculateButton.addActionListener(e -> calculateGrade());

        resetButton.addActionListener(e -> {
            nameField.setText("");
            for (JTextField field : marksFields) {
                field.setText("");
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setBackground(Color.WHITE);
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(190, 170, 220)
                ),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
            )
        );
    }

    private void calculateGrade() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter student name!"
            );
            return;
        }

        int total = 0;

        try {
            for (JTextField field : marksFields) {
                int marks = Integer.parseInt(field.getText().trim());

                if (marks < 0 || marks > 100) {
                    throw new IllegalArgumentException();
                }

                total += marks;
            }
        }catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter valid marks (0-100)!"
            );
            return;
        }

        double percentage = total / 5.0;
        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 75) {
            grade = "A";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        JOptionPane.showMessageDialog(
            this,
            "Student: " + name +
            "\nTotal Marks: " + total + "/500" +
            "\nPercentage: " + percentage + "%" +
            "\nGrade: " + grade,
            "Student Result",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            () -> new StudentGradeCalculatorGUI()
        );
    }
}
