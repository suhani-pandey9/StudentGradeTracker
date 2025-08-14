package org.StudentGradeTracker;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

	public class StudentGradeTracker extends JFrame {

	    private ArrayList<String> studentNames = new ArrayList<>();
	    private ArrayList<Double> studentGrades = new ArrayList<>();

	    private JTextField nameField, gradeField;
	    private JTextArea outputArea;

	    public StudentGradeTracker() {
	        setTitle("Student Grade Tracker");
	        setSize(500, 400);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        // Panel for inputs
	        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
	        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

	        JLabel nameLabel = new JLabel("Student Name:");
	        nameField = new JTextField();
	        JLabel gradeLabel = new JLabel("Grade:");
	        gradeField = new JTextField();

	        JButton addButton = new JButton("Add Student");
	        addButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                addStudent();
	            }
	        });

	        inputPanel.add(nameLabel);
	        inputPanel.add(nameField);
	        inputPanel.add(gradeLabel);
	        inputPanel.add(gradeField);
	        inputPanel.add(new JLabel()); // Empty cell
	        inputPanel.add(addButton);

	        // Output area
	        outputArea = new JTextArea();
	        outputArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(outputArea);

	        // Button panel
	        JPanel buttonPanel = new JPanel();
	        JButton summaryButton = new JButton("Show Summary");
	        summaryButton.addActionListener(e -> showSummary());

	        buttonPanel.add(summaryButton);

	        // Layout setup
	        setLayout(new BorderLayout(10, 10));
	        add(inputPanel, BorderLayout.NORTH);
	        add(scrollPane, BorderLayout.CENTER);
	        add(buttonPanel, BorderLayout.SOUTH);
	    }

	    private void addStudent() {
	        String name = nameField.getText().trim();
	        String gradeText = gradeField.getText().trim();

	        if (name.isEmpty() || gradeText.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Please enter both name and grade.");
	            return;
	        }

	        try {
	            double grade = Double.parseDouble(gradeText);
	            if (grade < 0 || grade > 100) {
	                JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.");
	                return;
	            }

	            studentNames.add(name);
	            studentGrades.add(grade);
	            outputArea.append("Added: " + name + " - " + grade + "\n");

	            nameField.setText("");
	            gradeField.setText("");
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(this, "Please enter a valid number for grade.");
	        }
	    }

	    private void showSummary() {
	        if (studentGrades.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "No student data available.");
	            return;
	        }

	        double sum = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
	        String topStudent = "", lowStudent = "";

	        for (int i = 0; i < studentGrades.size(); i++) {
	            double g = studentGrades.get(i);
	            sum += g;
	            if (g > highest) {
	                highest = g;
	                topStudent = studentNames.get(i);
	            }
	            if (g < lowest) {
	                lowest = g;
	                lowStudent = studentNames.get(i);
	            }
	        }

	        double average = sum / studentGrades.size();

	        outputArea.append("\n===== Summary Report =====\n");
	        outputArea.append("Total Students: " + studentGrades.size() + "\n");
	        outputArea.append(String.format("Average Grade: %.2f\n", average));
	        outputArea.append("Highest Grade: " + highest + " (" + topStudent + ")\n");
	        outputArea.append("Lowest Grade: " + lowest + " (" + lowStudent + ")\n");
	        outputArea.append("==========================\n");
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            StudentGradeTracker tracker = new StudentGradeTracker();
	            tracker.setVisible(true);
	        });
	    }
}
