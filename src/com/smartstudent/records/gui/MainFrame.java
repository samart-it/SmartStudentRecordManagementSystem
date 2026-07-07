package com.smartstudent.records.gui;

import com.smartstudent.records.exception.InvalidInputException;
import com.smartstudent.records.formatter.StudentSummaryFormatter;
import com.smartstudent.records.model.StudentRecord;
import com.smartstudent.records.model.SubjectResult;
import com.smartstudent.records.service.AuthService;
import com.smartstudent.records.service.SmartAdvisorService;
import com.smartstudent.records.service.StudentStore;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class MainFrame extends JFrame {
    private static final String LOGIN = "login";
    private static final String WORKSPACE = "workspace";

    private final AuthService authService = new AuthService();
    private final StudentStore store = new StudentStore();
    private final SmartAdvisorService advisor = new SmartAdvisorService();
    private final StudentSummaryFormatter formatter = new StudentSummaryFormatter();
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Programme", "Class", "Average", "Attendance", "Band"}, 0);
    private final JTable table = new JTable(model);
    private final JTextArea summary = new JTextArea();
    private final JTextField search = new JTextField(18);

    private final JTextField id = new JTextField(12);
    private final JTextField name = new JTextField(16);
    private final JTextField contact = new JTextField(14);
    private final JTextField programme = new JTextField("General Science", 16);
    private final JComboBox<String> classLevel = new JComboBox<>(new String[]{"SHS 1", "SHS 2", "SHS 3"});
    private final JTextField guardian = new JTextField(16);
    private final JSpinner attendance = new JSpinner(new SpinnerNumberModel(88.0, 0.0, 100.0, 1.0));

    private final JTextField subjectCode = new JTextField(10);
    private final JTextField subjectName = new JTextField(14);
    private final JSpinner score = new JSpinner(new SpinnerNumberModel(75, 0, 100, 1));

    private StudentRecord selected;

    public MainFrame() {
        super("Smart Student Record Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 700));
        setSize(1100, 700);
        setLocationRelativeTo(null);

        root.add(loginPanel(), LOGIN);
        root.add(workspacePanel(), WORKSPACE);
        add(root);
        refresh(store.all());
        cards.show(root, LOGIN);
    }

    private JPanel loginPanel() {
        JPanel page = page();
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.PANEL);
        form.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 220, 214)),
                javax.swing.BorderFactory.createEmptyBorder(28, 34, 28, 34)));

        JTextField username = new JTextField("manager", 16);
        JTextField password = new JTextField("2026", 16);
        JButton login = new JButton("Open Records");
        AppTheme.accentButton(login);

        row(form, 0, AppTheme.title("Smart Student Record Management System"), null);
        row(form, 1, AppTheme.section("Records Manager Login"), null);
        row(form, 2, new JLabel("Username"), username);
        row(form, 3, new JLabel("Password"), password);
        row(form, 4, new JLabel(""), login);

        login.addActionListener(event -> {
            try {
                authService.login(username.getText(), password.getText());
                cards.show(root, WORKSPACE);
            } catch (InvalidInputException ex) {
                error(ex.getMessage());
            }
        });
        page.add(form, BorderLayout.CENTER);
        return page;
    }

    private JPanel workspacePanel() {
        JPanel page = page();
        page.add(header(), BorderLayout.NORTH);

        table.setFont(AppTheme.BODY);
        table.setRowHeight(28);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                loadSelection();
            }
        });

        summary.setEditable(false);
        summary.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 13));

        JPanel tableArea = new JPanel(new BorderLayout(0, 10));
        tableArea.setOpaque(false);
        tableArea.add(searchPanel(), BorderLayout.NORTH);
        tableArea.add(new JScrollPane(table), BorderLayout.CENTER);
        tableArea.add(new JScrollPane(summary), BorderLayout.SOUTH);
        AppTheme.pad(tableArea);

        JPanel forms = new JPanel(new BorderLayout(0, 12));
        forms.setOpaque(false);
        forms.add(studentForm(), BorderLayout.NORTH);
        forms.add(resultForm(), BorderLayout.CENTER);
        AppTheme.pad(forms);

        page.add(tableArea, BorderLayout.CENTER);
        page.add(forms, BorderLayout.EAST);
        return page;
    }

    private JPanel header() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 4, 24));
        panel.add(AppTheme.title("Smart Student Records"), BorderLayout.NORTH);
        JLabel line = new JLabel("Track records, subject scores, attendance, guardians, and support action.");
        line.setFont(AppTheme.BODY);
        line.setForeground(AppTheme.MUTED);
        panel.add(line, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel searchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);
        JLabel label = new JLabel("Quick Search");
        label.setFont(AppTheme.BODY.deriveFont(java.awt.Font.BOLD));
        search.setFont(AppTheme.BODY);
        panel.add(label);
        panel.add(search);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                refresh(store.search(search.getText()));
            }

            public void removeUpdate(DocumentEvent e) {
                refresh(store.search(search.getText()));
            }

            public void changedUpdate(DocumentEvent e) {
                refresh(store.search(search.getText()));
            }
        });
        return panel;
    }

    private JPanel studentForm() {
        JPanel form = formPanel("Student Profile");
        row(form, 1, new JLabel("Record ID"), id);
        row(form, 2, new JLabel("Name"), name);
        row(form, 3, new JLabel("Contact"), contact);
        row(form, 4, new JLabel("Programme"), programme);
        row(form, 5, new JLabel("Class"), classLevel);
        row(form, 6, new JLabel("Guardian"), guardian);
        row(form, 7, new JLabel("Attendance"), attendance);

        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");
        AppTheme.button(add);
        AppTheme.button(update);
        AppTheme.accentButton(delete);
        AppTheme.button(clear);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(add);
        actions.add(update);
        actions.add(delete);
        actions.add(clear);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 8;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, c);

        add.addActionListener(event -> addRecord());
        update.addActionListener(event -> updateRecord());
        delete.addActionListener(event -> deleteRecord());
        clear.addActionListener(event -> clear());
        return form;
    }

    private JPanel resultForm() {
        JPanel form = formPanel("Subject Result");
        row(form, 1, new JLabel("Subject Code"), subjectCode);
        row(form, 2, new JLabel("Subject Name"), subjectName);
        row(form, 3, new JLabel("Score"), score);

        JButton addResult = new JButton("Add Score");
        JButton export = new JButton("Save Summary");
        AppTheme.button(addResult);
        AppTheme.accentButton(export);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addResult);
        actions.add(export);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, c);

        addResult.addActionListener(event -> addScore());
        export.addActionListener(event -> saveSummary());
        return form;
    }

    private JPanel formPanel(String title) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(AppTheme.PANEL);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createTitledBorder(title),
                javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        return panel;
    }

    private void addRecord() {
        try {
            StudentRecord record = new StudentRecord(id.getText(), name.getText(), contact.getText(),
                    programme.getText(), String.valueOf(classLevel.getSelectedItem()), guardian.getText());
            record.setAttendance(((Number) attendance.getValue()).doubleValue());
            store.add(record);
            selected = record;
            refresh(store.search(search.getText()));
            show(record);
            JOptionPane.showMessageDialog(this, "Record added.");
        } catch (InvalidInputException ex) {
            error(ex.getMessage());
        }
    }

    private void updateRecord() {
        if (!selected()) {
            return;
        }
        try {
            selected.setName(name.getText());
            selected.setContact(contact.getText());
            selected.setProgramme(programme.getText());
            selected.setClassLevel(String.valueOf(classLevel.getSelectedItem()));
            selected.setGuardianName(guardian.getText());
            selected.setAttendance(((Number) attendance.getValue()).doubleValue());
            refresh(store.search(search.getText()));
            show(selected);
        } catch (InvalidInputException ex) {
            error(ex.getMessage());
        }
    }

    private void deleteRecord() {
        if (!selected()) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete this record?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            store.delete(selected.getRecordId());
            clear();
            refresh(store.search(search.getText()));
            summary.setText("");
        }
    }

    private void addScore() {
        if (!selected()) {
            return;
        }
        try {
            selected.addResult(new SubjectResult(subjectCode.getText(), subjectName.getText(), (Integer) score.getValue()));
            subjectCode.setText("");
            subjectName.setText("");
            refresh(store.search(search.getText()));
            show(selected);
        } catch (InvalidInputException ex) {
            error(ex.getMessage());
        }
    }

    private void saveSummary() {
        if (!selected()) {
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File(selected.getRecordId() + "-summary.txt"));
        int option = chooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                Files.writeString(chooser.getSelectedFile().toPath(), summary.getText());
                JOptionPane.showMessageDialog(this, "Summary saved.");
            } catch (IOException ex) {
                error("Could not save summary: " + ex.getMessage());
            }
        }
    }

    private void loadSelection() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }
        String recordId = String.valueOf(model.getValueAt(row, 0));
        store.find(recordId).ifPresent(record -> {
            selected = record;
            id.setText(record.getRecordId());
            id.setEditable(false);
            name.setText(record.getName());
            contact.setText(record.getContact());
            programme.setText(record.getProgramme());
            classLevel.setSelectedItem(record.getClassLevel());
            guardian.setText(record.getGuardianName());
            attendance.setValue(record.getAttendance());
            show(record);
        });
    }

    private void refresh(List<StudentRecord> records) {
        model.setRowCount(0);
        for (StudentRecord record : records) {
            model.addRow(new Object[]{
                    record.getRecordId(),
                    record.getName(),
                    record.getProgramme(),
                    record.getClassLevel(),
                    String.format("%.1f", record.averageScore()),
                    String.format("%.1f%%", record.getAttendance()),
                    advisor.progressBand(record)
            });
        }
    }

    private void show(StudentRecord record) {
        summary.setText(formatter.format(record));
        summary.setCaretPosition(0);
    }

    private void clear() {
        selected = null;
        id.setEditable(true);
        id.setText("");
        name.setText("");
        contact.setText("");
        programme.setText("General Science");
        classLevel.setSelectedIndex(0);
        guardian.setText("");
        attendance.setValue(88.0);
        subjectCode.setText("");
        subjectName.setText("");
        table.clearSelection();
    }

    private boolean selected() {
        if (selected == null) {
            error("Select a student record first.");
            return false;
        }
        return true;
    }

    private JPanel page() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AppTheme.BACKGROUND);
        return panel;
    }

    private void row(JPanel panel, int row, Component label, Component input) {
        GridBagConstraints labelC = new GridBagConstraints();
        labelC.gridx = 0;
        labelC.gridy = row;
        labelC.anchor = GridBagConstraints.WEST;
        labelC.insets = new Insets(7, 7, 7, 12);
        if (input != null) {
            label.setFont(AppTheme.BODY.deriveFont(java.awt.Font.BOLD));
        }
        if (label instanceof JLabel) {
            ((JLabel) label).setHorizontalAlignment(SwingConstants.LEFT);
        }
        panel.add(label, labelC);

        if (input != null) {
            input.setFont(AppTheme.BODY);
            GridBagConstraints inputC = new GridBagConstraints();
            inputC.gridx = 1;
            inputC.gridy = row;
            inputC.weightx = 1.0;
            inputC.fill = GridBagConstraints.HORIZONTAL;
            inputC.insets = new Insets(7, 7, 7, 7);
            panel.add(input, inputC);
        }
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}
