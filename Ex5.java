package Lab7;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class Ex5 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Management");
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ── TOP: Title ───────────────────────────────────────────────────────
        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        // ── CENTER: Input fields + Table ─────────────────────────────────────
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 5, 10, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Labels row
        inputPanel.add(new JLabel("First name"));
        inputPanel.add(new JLabel("Last name"));
        inputPanel.add(new JLabel("Age"));
        inputPanel.add(new JLabel("Major"));
        inputPanel.add(new JLabel("")); // empty above button

        // Fields row
        JTextField firstField = new JTextField();
        JTextField lastField  = new JTextField();
        JTextField ageField   = new JTextField();
        JTextField majorField = new JTextField();

        JButton addBtn = new JButton("Add new");
        addBtn.setBackground(new Color(70, 160, 220));
        addBtn.setForeground(Color.white);
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setFocusPainted(false);

        inputPanel.add(firstField);
        inputPanel.add(lastField);
        inputPanel.add(ageField);
        inputPanel.add(majorField);
        inputPanel.add(addBtn);

        // ── Table ────────────────────────────────────────────────────────────
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("First name");
        model.addColumn("Last name");
        model.addColumn("Age");
        model.addColumn("Major");

        // Initial rows
        model.addRow(new Object[]{"AA", "Tola",   "21", "IT"});
        model.addRow(new Object[]{"AA", "Makara", "19", "IT"});

        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 13));
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);

        // ── Add button action ─────────────────────────────────────────────────
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String first = firstField.getText().trim();
                String last  = lastField.getText().trim();
                String age   = ageField.getText().trim();
                String major = majorField.getText().trim();

                if (first.isEmpty() || last.isEmpty() || age.isEmpty() || major.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                model.addRow(new Object[]{first, last, age, major});

                // Clear fields after adding
                firstField.setText("");
                lastField.setText("");
                ageField.setText("");
                majorField.setText("");
            }
        });

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        frame.add(centerPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}