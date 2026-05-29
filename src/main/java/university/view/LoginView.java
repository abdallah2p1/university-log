package university.view;

import university.controller.LoginController;
import university.model.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LoginView implements ActionListener {

    private JFrame frame;
    private JTextField studentIdField;
    private JPasswordField passwordField;
    private JLabel errorLabel;
    private LoginController controller;

    public LoginView() {
        this.controller = new LoginController();
        buildUI();
    }

    private void buildUI() {
        frame = new JFrame("University Portal - Login");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit();
            }
        });
        frame.setSize(460, 420);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setJMenuBar(buildMenuBar());

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(10, 22, 40));
        mainPanel.add(buildLoginCard(), BorderLayout.CENTER);
        frame.setContentPane(mainPanel);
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

    private JPanel buildLoginCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(10, 22, 40));
        card.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("Student Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setForeground(new Color(204, 221, 255));
        idLabel.setFont(new Font("Arial", Font.BOLD, 13));
        idLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        studentIdField = new JTextField();
        studentIdField.setAlignmentX(Component.LEFT_ALIGNMENT);
        studentIdField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        JLabel pwLabel = new JLabel("Password");
        pwLabel.setForeground(new Color(204, 221, 255));
        pwLabel.setFont(new Font("Arial", Font.BOLD, 13));
        pwLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        passwordField.setActionCommand("LOGIN");
        passwordField.addActionListener(this);

        errorLabel = new JLabel(" ", SwingConstants.CENTER);
        errorLabel.setForeground(new Color(255, 107, 107));
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        errorLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(120, 38));
        loginBtn.setMaximumSize(new Dimension(120, 38));
        loginBtn.setBackground(new Color(26, 115, 232));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 13));
        loginBtn.setFocusPainted(false);
        loginBtn.setActionCommand("LOGIN");
        loginBtn.addActionListener(this);

        JButton resetBtn = new JButton("Reset");
        resetBtn.setPreferredSize(new Dimension(120, 38));
        resetBtn.setMaximumSize(new Dimension(120, 38));
        resetBtn.setBackground(new Color(85, 85, 85));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFont(new Font("Arial", Font.BOLD, 13));
        resetBtn.setFocusPainted(false);
        resetBtn.setActionCommand("RESET");
        resetBtn.addActionListener(this);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setBackground(new Color(10, 22, 40));
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        btnRow.add(loginBtn);
        btnRow.add(resetBtn);

        card.add(Box.createVerticalGlue());
        card.add(title);
        card.add(Box.createVerticalStrut(20));
        card.add(idLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(studentIdField);
        card.add(Box.createVerticalStrut(12));
        card.add(pwLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(8));
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(btnRow);
        card.add(Box.createVerticalGlue());

        return card;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if ("LOGIN".equals(cmd)) {
            handleLogin();
        } else if ("RESET".equals(cmd)) {
            handleReset();
        } else if ("EXIT".equals(cmd)) {
            handleExit();
        }
    }

    private void handleLogin() {
        String id = studentIdField.getText().trim();
        String pw = new String(passwordField.getPassword());

        if (id.isEmpty() || pw.isEmpty()) {
            errorLabel.setText("Please enter Student ID and Password.");
            return;
        }

        Student student = controller.login(id, pw);
        if (student == null) {
            errorLabel.setText("Invalid Student ID or Password.");
            passwordField.setText("");
        } else {
            errorLabel.setText(" ");
            frame.dispose();
            new DashboardView(student).show();
        }
    }

    private void handleReset() {
        studentIdField.setText("");
        passwordField.setText("");
        errorLabel.setText(" ");
        studentIdField.requestFocus();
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
