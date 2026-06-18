import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame implements ActionListener {

    JTextField nameField, marksField, searchField;
    JButton addButton, deleteButton, searchButton, clearButton;

    JTable table;
    DefaultTableModel model;

    JLabel totalLabel, avgLabel, highestLabel, lowestLabel;

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField(10);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks:"));
        marksField = new JTextField(5);
        inputPanel.add(marksField);

        addButton = new JButton("Add");
        deleteButton = new JButton("Delete");
        searchButton = new JButton("Search");
        clearButton = new JButton("Clear");

        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        inputPanel.add(new JLabel("Search Name:"));
        searchField = new JTextField(10);
        inputPanel.add(searchField);

        inputPanel.add(searchButton);
        inputPanel.add(clearButton);

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 10, 10));

        totalLabel = new JLabel("Total Students: 0", SwingConstants.CENTER);
        avgLabel = new JLabel("Average: 0", SwingConstants.CENTER);
        highestLabel = new JLabel("Highest: 0", SwingConstants.CENTER);
        lowestLabel = new JLabel("Lowest: 0", SwingConstants.CENTER);

        statsPanel.add(totalLabel);
        statsPanel.add(avgLabel);
        statsPanel.add(highestLabel);
        statsPanel.add(lowestLabel);

        topPanel.add(inputPanel);
        topPanel.add(statsPanel);

        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {"Name", "Marks", "Grade", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTON EVENTS =====
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        searchButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    String getGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 80) return "B";
        else if (marks >= 70) return "C";
        else if (marks >= 60) return "D";
        else return "F";
    }

    String getStatus(int marks) {
        return marks >= 40 ? "Pass" : "Fail";
    }

    void updateStats() {
        int rows = model.getRowCount();

        if (rows == 0) {
            totalLabel.setText("Total Students: 0");
            avgLabel.setText("Average: 0");
            highestLabel.setText("Highest: 0");
            lowestLabel.setText("Lowest: 0");
            return;
        }

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int i = 0; i < rows; i++) {
            int marks = Integer.parseInt(model.getValueAt(i, 1).toString());

            sum += marks;

            if (marks > highest) highest = marks;
            if (marks < lowest) lowest = marks;
        }

        double avg = (double) sum / rows;

        totalLabel.setText("Total Students: " + rows);
        avgLabel.setText("Average: " + String.format("%.2f", avg));
        highestLabel.setText("Highest: " + highest);
        lowestLabel.setText("Lowest: " + lowest);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            try {
                String name = nameField.getText().trim();
                int marks = Integer.parseInt(marksField.getText().trim());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter student name");
                    return;
                }

                String grade = getGrade(marks);
                String status = getStatus(marks);

                model.addRow(new Object[]{name, marks, grade, status});

                updateStats();

                nameField.setText("");
                marksField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid marks");
            }
        }

        if (e.getSource() == deleteButton) {
            int row = table.getSelectedRow();

            if (row != -1) {
                model.removeRow(row);
                updateStats();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row first");
            }
        }

        if (e.getSource() == searchButton) {
            String searchName = searchField.getText().trim();
            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {
                String name = model.getValueAt(i, 0).toString();

                if (name.equalsIgnoreCase(searchName)) {
                    table.setRowSelectionInterval(i, i);
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }
        }

        if (e.getSource() == clearButton) {
            nameField.setText("");
            marksField.setText("");
            searchField.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}