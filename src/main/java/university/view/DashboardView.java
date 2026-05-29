package university.view;

import university.model.Student;
import university.model.Subject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class DashboardView implements ActionListener {

    private JFrame frame;
    private final Student student;

    public DashboardView(Student student) {
        this.student = student;
        buildUI();
    }

    private void buildUI() {
        frame = new JFrame("University Portal - Student Dashboard");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit();
            }
        });
        frame.setSize(760, 600);
        frame.setLocationRelativeTo(null);
        frame.setJMenuBar(buildMenuBar());

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(240, 244, 248));
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel infoCard = buildInfoCard();
        infoCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPanel settingsCard = buildSettingsCard();
        settingsCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPanel gradesSection = buildGradesSection();
        gradesSection.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(infoCard);
        content.add(Box.createVerticalStrut(20));
        content.add(settingsCard);
        content.add(Box.createVerticalStrut(20));
        content.add(gradesSection);

        // Wrap in NORTH so content takes its preferred height inside the scroll pane
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(240, 244, 248));
        wrapper.add(content, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        frame.setContentPane(scroll);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setActionCommand("EXIT");
        exitItem.addActionListener(this);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        return menuBar;
    }

    private JPanel buildInfoCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel header = new JLabel("Student Info");
        header.setFont(new Font("Arial", Font.BOLD, 15));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel grid = new JPanel(new GridLayout(5, 2, 12, 8));
        grid.setBackground(Color.WHITE);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        addInfoRow(grid, "Student ID:", student.getStudentId());
        addInfoRow(grid, "Name:",       student.getNameEnglish());
        addInfoRow(grid, "Major:",      student.getMajor());
        addInfoRow(grid, "Birthplace:", student.getBirthplace());
        addInfoRow(grid, "Reg. Date:",  student.getRegistrationDate());

        card.add(header);
        card.add(Box.createVerticalStrut(6));
        card.add(sep);
        card.add(Box.createVerticalStrut(8));
        card.add(grid);

        return card;
    }

    private void addInfoRow(JPanel grid, String key, String value) {
        JLabel k = new JLabel(key);
        k.setFont(new Font("Arial", Font.BOLD, 12));
        JLabel v = new JLabel(value);
        v.setFont(new Font("Arial", Font.PLAIN, 12));
        grid.add(k);
        grid.add(v);
    }

    private JPanel buildSettingsCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel header = new JLabel("Settings");
        header.setFont(new Font("Arial", Font.BOLD, 15));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel semLabel = new JLabel("Semester:");
        semLabel.setFont(new Font("Arial", Font.BOLD, 12));
        semLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Extra interactive component 1: JComboBox
        JComboBox<String> semesterCombo = new JComboBox<>(new String[]{"Fall", "Spring", "Summer"});
        semesterCombo.setSelectedItem("Fall");
        semesterCombo.setMaximumSize(new Dimension(200, 30));
        semesterCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Extra interactive component 2: JCheckBox
        JCheckBox notifyCheck = new JCheckBox("Enable email notifications");
        notifyCheck.setSelected(true);
        notifyCheck.setBackground(Color.WHITE);
        notifyCheck.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(header);
        card.add(Box.createVerticalStrut(6));
        card.add(sep);
        card.add(Box.createVerticalStrut(8));
        card.add(semLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(semesterCombo);
        card.add(Box.createVerticalStrut(8));
        card.add(notifyCheck);

        return card;
    }

    private JPanel buildGradesSection() {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setBackground(Color.WHITE);
        section.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel header = new JLabel("Semester Grades");
        header.setFont(new Font("Arial", Font.BOLD, 15));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] cols = {"Code", "Subject", "Midterm", "Absences"};
        DefaultTableModel tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        for (Subject s : student.getSubjects()) {
            tableModel.addRow(new Object[]{
                    s.getCode(), s.getName(), s.getMidterm(), s.getAbsences()
            });
        }

        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        tableScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));
        tableScroll.setPreferredSize(new Dimension(700, 160));

        section.add(header);
        section.add(Box.createVerticalStrut(6));
        section.add(sep);
        section.add(Box.createVerticalStrut(8));
        section.add(tableScroll);

        return section;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if ("EXIT".equals(e.getActionCommand())) {
            handleExit();
        }
    }

    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public void show() {
        frame.setVisible(true);
    }
}
