package com.student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class StudentGUI extends JFrame {

    private final StudentDAO dao = new StudentDAO();

    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField emailField;

    private JTable table;
    private DefaultTableModel tableModel;

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(980, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(root);

        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createCenterPanel(), BorderLayout.CENTER);

        refreshTable();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(new EmptyBorder(0, 0, 8, 0));

        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Add, update, delete, search, and browse students easily");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(110, 110, 110));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);
        return header;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new GridLayout(1, 2, 18, 18));
        center.add(createFormCard());
        center.add(createTableCard());
        return center;
    }

    private JPanel createFormCard() {
        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel sectionTitle = new JLabel("Student Details");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        card.add(sectionTitle, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        emailField = new JTextField();

        styleField(idField);
        styleField(nameField);
        styleField(ageField);
        styleField(emailField);

        int y = 0;
        addFormRow(form, g, y++, "ID", idField);
        addFormRow(form, g, y++, "Name", nameField);
        addFormRow(form, g, y++, "Age", ageField);
        addFormRow(form, g, y++, "Email", emailField);

        card.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(3, 2, 12, 12));

        JButton addBtn = createButton("Add Student");
        JButton updateBtn = createButton("Update Student");
        JButton deleteBtn = createButton("Delete Student");
        JButton searchBtn = createButton("Search by ID");
        JButton clearBtn = createButton("Clear Fields");
        JButton refreshBtn = createButton("Refresh Table");

        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        searchBtn.addActionListener(e -> searchStudent());
        clearBtn.addActionListener(e -> clearFields());
        refreshBtn.addActionListener(e -> refreshTable());

        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);
        buttons.add(searchBtn);
        buttons.add(clearBtn);
        buttons.add(refreshBtn);

        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createTableCard() {
        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel sectionTitle = new JLabel("Students List");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        card.add(sectionTitle, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Email"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setPreferredSize(new Dimension(header.getWidth(), 34));

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                idField.setText(tableModel.getValueAt(table.getSelectedRow(), 0).toString());
                nameField.setText(tableModel.getValueAt(table.getSelectedRow(), 1).toString());
                ageField.setText(tableModel.getValueAt(table.getSelectedRow(), 2).toString());
                emailField.setText(tableModel.getValueAt(table.getSelectedRow(), 3).toString());
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        card.add(scrollPane, BorderLayout.CENTER);

        JLabel hint = new JLabel("Tip: click any row to load it into the form");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 13));
        hint.setForeground(new Color(110, 110, 110));
        card.add(hint, BorderLayout.SOUTH);

        return card;
    }

    private void addFormRow(JPanel panel, GridBagConstraints g, int row, String label, JTextField field) {
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0.2;
        panel.add(new JLabel(label + ":"), g);

        g.gridx = 1;
        g.weightx = 0.8;
        panel.add(field, g);
    }

    private void styleField(JTextField field) {
        field.setPreferredSize(new Dimension(220, 36));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(120, 40));
        return button;
    }

  private void addStudent() {
    String name = nameField.getText().trim();
    String ageText = ageField.getText().trim();
    String email = emailField.getText().trim();

    if (name.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
        showMessage("Please fill Name, Age, and Email.", "Validation");
        return;
    }

    try {
        int age = Integer.parseInt(ageText);

        boolean added = dao.addStudent(name, age, email);

        if (added) {
            showMessage("Student added successfully.", "Success");
            clearFields();
            refreshTable();
        } else {
            showMessage("Email already exists or insert failed.", "Error");
        }

    } catch (NumberFormatException ex) {
        showMessage("Age must be a valid number.", "Validation");
    }
}

    private void updateStudent() {
        String idText = idField.getText().trim();
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String email = emailField.getText().trim();

        if (idText.isEmpty() || name.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            showMessage("Please fill ID, Name, Age, and Email.", "Validation");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            int age = Integer.parseInt(ageText);

            if (dao.updateStudent(id, name, age, email)) {
                showMessage("Student updated successfully.", "Success");
                clearFields();
                refreshTable();
            } else {
                showMessage("No student found with this ID.", "Info");
            }

        } catch (NumberFormatException ex) {
            showMessage("ID and Age must be valid numbers.", "Validation");
        }
    }

    private void deleteStudent() {
        String idText = idField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please enter student ID.", "Validation");
            return;
        }

        try {
            int id = Integer.parseInt(idText);

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                if (dao.deleteStudent(id)) {
                    showMessage("Student deleted successfully.", "Success");
                    clearFields();
                    refreshTable();
                } else {
                    showMessage("No student found with this ID.", "Info");
                }
            }

        } catch (NumberFormatException ex) {
            showMessage("ID must be a valid number.", "Validation");
        }
    }

    private void searchStudent() {
        String idText = idField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please enter student ID.", "Validation");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            Object[] student = dao.getStudentById(id);

            if (student != null) {
                idField.setText(student[0].toString());
                nameField.setText(student[1].toString());
                ageField.setText(student[2].toString());
                emailField.setText(student[3].toString());
                showMessage("Student found.", "Success");
            } else {
                showMessage("No student found with this ID.", "Info");
            }

        } catch (NumberFormatException ex) {
            showMessage("ID must be a valid number.", "Validation");
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Object[]> students = dao.getAllStudents();

        for (Object[] row : students) {
            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        emailField.setText("");
        table.clearSelection();
    }

    private void showMessage(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}