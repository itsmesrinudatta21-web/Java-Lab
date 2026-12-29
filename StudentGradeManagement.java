import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentGradeManagement extends JFrame {

    JTextField idField, nameField, javaField, dbmsField, seField;
    JTextField searchField;

    DefaultTableModel model;
    JTable table;

    StudentGradeManagement() {

        setTitle("Student Grade Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 245, 255));

        // Main layout
        setLayout(new BorderLayout(10, 10));

        // ---------- TITLE ----------
        JLabel title = new JLabel(
                "STUDENT GRADE MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(40, 70, 140));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        // ---------- SEARCH ----------
        JPanel searchPanel = new JPanel();

        searchPanel.add(new JLabel("Search Student:"));

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        // ---------- TABLE ----------
        String[] columns = {
                "ID",
                "Name",
                "Java",
                "DBMS",
                "SE",
                "Total",
                "Percentage",
                "Grade",
                "Result"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setDefaultRenderer(
        Object.class,
        new javax.swing.table.DefaultTableCellRenderer() {

            @Override
            public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                java.awt.Component component =
                        super.getTableCellRendererComponent(
                                table, value, isSelected,
                                hasFocus, row, column);

                String result =
                        table.getValueAt(row, 8).toString();

                if (result.equals("PASS")) {
                    component.setForeground(
                            new java.awt.Color(0, 140, 70));
                } else if (result.equals("FAIL")) {
                    component.setForeground(
                            new java.awt.Color(200, 40, 40));
                } else {
                    component.setForeground(
                            java.awt.Color.BLACK);
                }

                return component;
            }
        }
);

        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setGridColor(new Color(210, 215, 225));
        table.getTableHeader().setBackground(new Color(60, 100, 180));
        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane tableScroll = new JScrollPane(table);

        // ---------- TOP AREA ----------
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(searchPanel, BorderLayout.NORTH);
        topPanel.add(tableScroll, BorderLayout.CENTER);

        add(topPanel, BorderLayout.CENTER);

        // ---------- STUDENT DETAILS ----------
        JPanel detailsPanel = new JPanel(
                new GridLayout(5, 2, 8, 8)
        );

        detailsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Details"
                )
        );

        idField = new JTextField();
        nameField = new JTextField();
        javaField = new JTextField();
        dbmsField = new JTextField();
        seField = new JTextField();

        detailsPanel.add(new JLabel("Student ID:"));
        detailsPanel.add(idField);

        detailsPanel.add(new JLabel("Student Name:"));
        detailsPanel.add(nameField);

        detailsPanel.add(new JLabel("Java Marks:"));
        detailsPanel.add(javaField);

        detailsPanel.add(new JLabel("DBMS Marks:"));
        detailsPanel.add(dbmsField);

        detailsPanel.add(new JLabel("SE Marks:"));
        detailsPanel.add(seField);

        // ---------- BUTTONS ----------
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update");
        JButton resetButton = new JButton("Reset");
        JButton deleteButton = new JButton("Delete Selected");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(deleteButton);
        addButton.setBackground(new Color(70, 170, 100));
        addButton.setForeground(Color.WHITE);
        updateButton.setBackground(new Color(70, 120, 200));
        updateButton.setForeground(Color.WHITE);

        resetButton.setBackground(new Color(230, 170, 60));
        resetButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(210, 70, 70));
        deleteButton.setForeground(Color.WHITE);

        // ---------- BOTTOM ----------
        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 20, 15, 20)
        );

        bottomPanel.add(detailsPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // ---------- ACTIONS ----------

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());

        resetButton.addActionListener(e -> clearFields());

        deleteButton.addActionListener(e -> deleteStudent());

        searchButton.addActionListener(e -> searchStudent());

        showAllButton.addActionListener(e -> clearSearch());

        // ---------- SELECT TABLE ROW ----------
        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                idField.setText(
                        model.getValueAt(row, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(row, 1).toString()
                );

                javaField.setText(
                        model.getValueAt(row, 2).toString()
                );

                dbmsField.setText(
                        model.getValueAt(row, 3).toString()
                );

                seField.setText(
                        model.getValueAt(row, 4).toString()
                );
            }
        });

        setVisible(true);
        idField.requestFocusInWindow();

        idField.addActionListener(e -> nameField.requestFocusInWindow());
        nameField.addActionListener(e -> javaField.requestFocusInWindow());
        javaField.addActionListener(e -> dbmsField.requestFocusInWindow());
        dbmsField.addActionListener(e -> seField.requestFocusInWindow());
        seField.addActionListener(e -> addButton.doClick());
    }

    // ---------- ADD STUDENT ----------

    void addStudent() {

        try {

            String id = idField.getText();
            String name = nameField.getText();

            int javaMarks =
                    Integer.parseInt(javaField.getText());

            int dbmsMarks =
                    Integer.parseInt(dbmsField.getText());

            int seMarks =
                    Integer.parseInt(seField.getText());

            int total =
                    javaMarks + dbmsMarks + seMarks;

            double percentage =
                    total / 3.0;

            String grade =
                    getGrade(percentage);

            String result =
                    percentage >= 50 ? "PASS" : "FAIL";

            model.addRow(new Object[]{
                    id,
                    name,
                    javaMarks,
                    dbmsMarks,
                    seMarks,
                    total,
                    String.format("%.2f", percentage),
                    grade,
                    result
            });

            clearFields();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid details."
            );
        }
    }

    // ---------- GRADE ----------

    String getGrade(double percentage) {

        if (percentage >= 90)
            return "A+";

        else if (percentage >= 80)
            return "A";

        else if (percentage >= 70)
            return "B";

        else if (percentage >= 60)
            return "C";

        else if (percentage >= 50)
            return "D";

        else
            return "F";
    }

    // ---------- DELETE ----------

    void deleteStudent() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            model.removeRow(row);

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student."
            );
        }
    }

    // ---------- SEARCH ----------

    void searchStudent() {

        String search =
                searchField.getText().toLowerCase();

        for (int i = 0;
             i < model.getRowCount();
             i++) {

            String id =
                    model.getValueAt(i, 0)
                            .toString()
                            .toLowerCase();

            String name =
                    model.getValueAt(i, 1)
                            .toString()
                            .toLowerCase();

            if (id.contains(search)
                    || name.contains(search)) {

                table.setRowSelectionInterval(i, i);

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Student not found."
        );
    }

    // ---------- CLEAR SEARCH ----------

    void clearSearch() {

        searchField.setText("");

        table.clearSelection();
    }

    // ---------- CLEAR FIELDS ----------

    void clearFields() {

        idField.setText("");
        nameField.setText("");
        javaField.setText("");
        dbmsField.setText("");
        seField.setText("");

        table.clearSelection();
    }
    void updateStudent() {

    int row = table.getSelectedRow();

    if (row < 0) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a student to update."
        );
        return;
    }

    try {

        String id = idField.getText();
        String name = nameField.getText();

        int javaMarks =
                Integer.parseInt(javaField.getText());

        int dbmsMarks =
                Integer.parseInt(dbmsField.getText());

        int seMarks =
                Integer.parseInt(seField.getText());

        int total =
                javaMarks + dbmsMarks + seMarks;

        double percentage =
                total / 3.0;

        String grade =
                getGrade(percentage);

        String result =
                percentage >= 50 ? "PASS" : "FAIL";

        model.setValueAt(id, row, 0);
        model.setValueAt(name, row, 1);
        model.setValueAt(javaMarks, row, 2);
        model.setValueAt(dbmsMarks, row, 3);
        model.setValueAt(seMarks, row, 4);
        model.setValueAt(total, row, 5);
        model.setValueAt(
                String.format("%.2f", percentage), row, 6);
        model.setValueAt(grade, row, 7);
        model.setValueAt(result, row, 8);

        clearFields();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter valid details."
        );
    }
}

    // ---------- MAIN ----------

    public static void main(String[] args) {

        new StudentGradeManagement();
    }
}
