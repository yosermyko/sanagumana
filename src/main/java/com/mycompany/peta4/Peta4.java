/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.peta4;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Peta4 extends JFrame {
    static Student currentStudent = null;
    static final Color NAVY = new Color(20, 35, 60);
    static final Color BLUE = new Color(45, 105, 190);
    static final Color LIGHT_BLUE = new Color(232, 241, 252);
    static final Color WHITE = Color.WHITE;
    static final Color BG = new Color(245, 247, 251);
    static final Color TEXT = new Color(35, 45, 60);
    static final Color MUTED = new Color(120, 130, 145);
    static final Color GREEN = new Color(38, 166, 110);
    static final Color ORANGE = new Color(240, 155, 55);
    static final Color RED = new Color(220, 80, 80);
    static final Color BORDER = new Color(225, 229, 236);

    static final int TOTAL_STUDENTS = 43;
    static final double REQUIRED_HOURS = 320;

    static String[] STUDENT_NAMES = {
                    "Agustin, John Lennard", "Alde, Earl Thomas", "Aumentado, Keith Darren", "Carlos, Joshua Aaron", "Chow, Kin Hei Harvey", "Dabalos, Danheil", "De Guia, Jhustine", "Dela Cruz, Ian Cyrus", "Delos Santos, Reign", "Dionesio, Ivan Xander", "Elorde, Myco Rio Angelo", "Espino, Gabriel Ranola", "Espino, Mark Renzo", "Fisco, Yomi", "Ignacio, Jiro Marvin", "Jumawan, Charles Kent", "Kim, Myko Iree", "Lacon, Pierre", "Lopez, Adrian", "Manalastas, Jarwin", "Marasigan, Khen", "Nanaumi, Rhiam Javen", "Ocampo, Michael Paulo", "Perez, Gin Wallace", "Robles, Ryu", "Salvador, Dion Rafael", "San Jose, Dan Can", "Santos, Jafet", "Santos, Kenneth", "Sarto, Joseph Andrew", "Sedgwick, Joshua Roy", "Sionecio, Mike Gerald", "Teodoro, Yoseff Rayne", "Centeno, Eunice", "Comia, Sabrina Margaret", "Pagdangan, Rheadenz", "Paras, Marie Rafaela", "Pasco, Cristalyn", "Paule, Jhiane Miles", "Ranes, Sabrina Raven", "Santiago, Amber Zhanne", "Tamayo, Yohan Eunice", "Tropicales, Sophia"
    };

    static class Student {
        String name;
        String timeIn = "";
        String timeOut = "";
        String status = "Absent";
        String attendanceDate = "";
        String hoursWorkedFormatted = "";
        double completedHours = 0;
        List<Report> reports = new ArrayList<>();

        Student(String name) {
            this.name = name;
        }

        double getRemainingHours() {
            return Math.max(0, REQUIRED_HOURS - completedHours);
        }

        double getProgress() {
            return Math.min(100, (completedHours / REQUIRED_HOURS) * 100);
        }
    }

static class Report {
    String date;
    String time;
    String description;

    Report(String date, String time, String description) {
        this.date = date;
        this.time = time;
        this.description = description;
    }
}

    static Student[] students = new Student[TOTAL_STUDENTS];

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        for (int i = 0; i < TOTAL_STUDENTS; i++) {
            students[i] = new Student(STUDENT_NAMES[i]);
        }

        SwingUtilities.invokeLater(() -> new Peta4());
    }

public Peta4() {
    setTitle("Work Immersion Monitoring System");
    setSize(1250, 760);
    setMinimumSize(new Dimension(1100, 680));
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    showLogin();
    setVisible(true);
}

Student findStudent(String studentName) {
    for (Student s : students) {
        if (s.name.equals(studentName)) {
            return s;
        }
    }
    return null;
}

    void showLogin() {
        getContentPane().removeAll();
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(BG);

        JPanel loginCard = new JPanel();
        loginCard.setPreferredSize(new Dimension(520, 590));
        loginCard.setBorder(new EmptyBorder(40, 45, 40, 45));
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("WIMS");
        logo.setFont(new Font("Arial", Font.BOLD, 70));
        logo.setForeground(NAVY);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(logo);

        JLabel logoSub = new JLabel("Work Immersion Monitoring System");
        logoSub.setFont(new Font("Arial", Font.PLAIN, 20));
        logoSub.setForeground(MUTED);
        logoSub.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(logoSub);
        
        JLabel subsub = new JLabel ("(For Students, By Students)");
        subsub.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); 
        subsub.setFont (new Font("Arial", Font.ITALIC, 16));
        subsub.setForeground(NAVY);
        subsub.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(subsub);
        

        loginCard.add(Box.createVerticalStrut(85));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        usernameLabel.setForeground(TEXT);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(usernameLabel);
        loginCard.add(Box.createVerticalStrut(7));

        JTextField usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 13));
        loginCard.add(usernameField);

        loginCard.add(Box.createVerticalStrut(18));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        passwordLabel.setForeground(TEXT);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(7));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 13));
        loginCard.add(passwordField);

        loginCard.add(Box.createVerticalStrut(28));

        JButton loginButton = createPrimaryButton("LOGIN");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setFont(new Font("Arial", Font.PLAIN, 13));
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginCard.add(loginButton);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

           if (username.equals("Myko Iree Kim") && password.equals("Myko123")) {
    currentStudent = findStudent("Kim, Myko Iree");
    if (currentStudent != null) {
        showStudentDashboard();
    } else {
        showMessage("Student record not found.");
    }

} else if (username.equals("admin") && password.equals("admin123")) {
                showAdminDashboard();
            } else {
                showMessage("Invalid username or password.");
            }
        });

        passwordField.addActionListener(e -> loginButton.doClick());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        background.add(loginCard, gbc);

        setContentPane(background);
        refreshScreen();
    }

    void showAdminDashboard() {
        getContentPane().removeAll();
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);

        JPanel sidebar = createAdminSidebar();
        JPanel content = createAdminHome();

        root.add(sidebar, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        refreshScreen();
    }

    JPanel createAdminSidebar() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(235, 760));
        panel.setBackground(NAVY);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel logoPanel = new JPanel();
        logoPanel.setBorder(new EmptyBorder(25, 20, 25, 15));
        logoPanel.setBackground(NAVY);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("ADMIN PANEL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel sub = new JLabel("WORK IMMERSION MONITORING SYSTEM");
        sub.setForeground(new Color(165, 185, 215));
        sub.setFont(new Font("Arial", Font.PLAIN, 10));

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(4));
        logoPanel.add(sub);

        panel.add(logoPanel);
        panel.add(createSideButton("Dashboard", e -> showAdminDashboard()));
        panel.add(createSideButton("Full Attendance", e -> showAdminAttendance()));
        panel.add(createSideButton("Reports", e -> showAdminReports()));

        panel.add(Box.createVerticalGlue());

        JButton logout = createSideButton("Log Out", e -> logout());
        panel.add(logout);
        panel.add(Box.createVerticalStrut(15));

        return panel;
    }

    JPanel createAdminHome() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.add(createHeader("Admin Dashboard", "Overview of student work immersion attendance"), BorderLayout.NORTH);
    
        JPanel body = new JPanel();
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(25, 30, 25, 30));
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 0));
        cards.setBackground(BG);

        int present = getPresentToday();
        int completed = getCompletedStudents();

        cards.add(createCard("TOTAL STUDENTS", String.valueOf(TOTAL_STUDENTS), BLUE));
        cards.add(createCard("PRESENT TODAY", String.valueOf(present), GREEN));
        cards.add(createCard("COMPLETED 320 HRS", String.valueOf(completed), ORANGE));

        body.add(cards);
        body.add(Box.createVerticalStrut(25));

        JPanel presentPanel = new JPanel();
        presentPanel.setLayout(new BorderLayout());
        presentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel presentTitle = new JLabel("Students Present Today");
        presentTitle.setFont(new Font("Arial", Font.BOLD, 22));
        presentTitle.setForeground(TEXT);
        presentPanel.add(presentTitle, BorderLayout.NORTH);

        DefaultListModel<String> presentListModel = new DefaultListModel<>();
        for (Student s : students) {
            if (!s.timeIn.isEmpty()) {
                presentListModel.addElement(s.name + " " + s.timeIn);
            }
        }

        if (presentListModel.isEmpty()) {
            presentListModel.addElement("No students have timed in today.");
        }

        JList<String> presentList = new JList<>(presentListModel);
        presentList.setFont(new Font("Arial", Font.PLAIN, 13));
        presentList.setFixedCellHeight(35);
        presentPanel.add(new JScrollPane(presentList), BorderLayout.CENTER);

        body.add(presentPanel);
        body.add(Box.createVerticalStrut(25));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BorderLayout());
        infoPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel infoTitle = new JLabel("Attendance Information");
        infoTitle.setFont(new Font("Arial", Font.BOLD, 22));
        infoTitle.setForeground(TEXT);
        infoPanel.add(infoTitle, BorderLayout.NORTH);

        JLabel info = new JLabel("• Present today: " + present + " students" + "                                                         • Completed 320 hours: " + completed + " students");
        info.setFont(new Font("Arial", Font.PLAIN, 16));
        info.setForeground(MUTED);
        infoPanel.add(info, BorderLayout.CENTER);

        body.add(infoPanel);

        main.add(new JScrollPane(body, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);
        return main;
    }

    void showAdminAttendance() {
        getContentPane().removeAll();
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(createAdminSidebar(), BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Color.WHITE);

        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(NAVY);
        header.setPreferredSize(new Dimension(0, 140));

        JLabel title = new JLabel("WIMS ADMIN ATTENDANCE");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Urbanist", Font.BOLD, 28));
        header.add(title);

        Border headerBorder = BorderFactory.createLineBorder(Color.BLACK, 5);
        header.setBorder(headerBorder);
        main.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(null);
        content.setBackground(Color.WHITE);

        JLabel studentName = new JLabel("Student Name:");
        studentName.setFont(new Font("Arial", Font.BOLD, 14));
        studentName.setBounds(30, 3, 300, 40);
        content.add(studentName);

        JLabel date = new JLabel("Date:");
        date.setFont(new Font("Arial", Font.BOLD, 14));
        date.setBounds(30, 30, 300, 40);
        content.add(date);

        JLabel time = new JLabel("Time:");
        time.setFont(new Font("Arial", Font.BOLD, 14));
        time.setBounds(30, 57, 300, 40);
        content.add(time);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");

        JLabel currentDate = new JLabel(LocalDate.now().toString());
        currentDate.setFont(new Font("Arial", Font.BOLD, 14));
        currentDate.setBounds(700, 30, 300, 40);
        content.add(currentDate);

        JLabel currentTime = new JLabel();
        currentTime.setFont(new Font("Arial", Font.BOLD, 14));
        currentTime.setBounds(700, 57, 300, 40);
        content.add(currentTime);

        Timer timer = new Timer(1000, e -> {
            currentTime.setText(LocalTime.now().format(format));
        });
        currentTime.setText(LocalTime.now().format(format));
        timer.start();

        String[] columnNames = {"Students", "Time In", "Time Out", "Status", "Hours Worked"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < 43; i++) {
            model.addRow(new Object[] {"", "", "", "", ""});
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setCellSelectionEnabled(false);
        table.setColumnSelectionAllowed(false);
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setGridColor(Color.BLACK);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 17));
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        content.add(scrollPane);

        content.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                scrollPane.setBounds(30, 135, content.getWidth() - 60, content.getHeight() - 150);
            }
        });

        String[] studentsDropdown = {
            "Select Student:", "Agustin, John Lennard", "Alde, Earl Thomas", "Aumentado, Keith Darren", "Carlos, Joshua Aaron", "Chow, Kin Hei Harvey", "Dabalos, Danheil", "De Guia, Jhustine", "Dela Cruz, Ian Cyrus", "Delos Santos, Reign", "Dionesio, Ivan Xander", "Elorde, Myco Rio Angelo", "Espino, Gabriel Ranola", "Espino, Mark Renzo", "Fisco, Yomi", "Ignacio, Jiro Marvin", "Jumawan, Charles Kent", "Kim, Myko Iree", "Lacon, Pierre", "Lopez, Adrian", "Manalastas, Jarwin", "Marasigan, Khen", "Nanaumi, Rhiam Javen", "Ocampo, Michael Paulo", "Perez, Gin Wallace", "Robles, Ryu", "Salvador, Dion Rafael", "San Jose, Dan Can", "Santos, Jafet", "Santos, Kenneth", "Sarto, Joseph Andrew", "Sedgwick, Joshua Roy", "Sionecio, Mike Gerald", "Teodoro, Yoseff Rayne", "Centeno, Eunice", "Comia, Sabrina Margaret", "Pagdangan, Rheadenz", "Paras, Marie Rafaela", "Pasco, Cristalyn", "Paule, Jhiane Miles", "Ranes, Sabrina Raven", "Santiago, Amber Zhanne", "Tamayo, Yohan Eunice", "Tropicales, Sophia"
        };

        for (int i = 0; i < TOTAL_STUDENTS; i++) {
            model.setValueAt(students[i].name, i, 0);
            model.setValueAt(students[i].timeIn, i, 1);
            model.setValueAt(students[i].timeOut, i, 2);
            model.setValueAt(students[i].status, i, 3);
            model.setValueAt(students[i].hoursWorkedFormatted, i, 4);
        }

        JComboBox<String> list = new JComboBox<>(studentsDropdown);
        list.setBackground(Color.WHITE);
        list.setFont(new Font("Arial", Font.BOLD, 14));
        list.setBounds(700, 7, 300, 30);
        content.add(list);

        JButton inButton = new JButton("TIME IN");
        inButton.setBackground(new Color(0xAEC6CF));
        inButton.setFont(new Font("Arial", Font.BOLD, 14));
        inButton.setBounds(30, 95, 242, 30);
        inButton.setFocusable(false);
        content.add(inButton);
        
        JButton outButton = new JButton("TIME OUT");
        outButton.setBackground(new Color(0xAEC6CF));
        outButton.setFont(new Font("Arial", Font.BOLD, 14));
        outButton.setBounds(277, 95, 242, 30);
        outButton.setFocusable(false);
        content.add(outButton);
        
        inButton.addActionListener(e -> {
            String studentSelect = list.getSelectedItem().toString();
            if (studentSelect.equals("Select Student:")) {
                JOptionPane.showMessageDialog(null, "Please select a student.", "Select a student.", JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (int i = 0; i < model.getRowCount(); i++) {
                    Object value = model.getValueAt(i, 0);
                    if (value != null && value.toString().equals(studentSelect)) {
                        Object timeIn = model.getValueAt(i, 1);
                        if (timeIn != null && !timeIn.toString().equals("")) {
                            JOptionPane.showMessageDialog(null, "This student has already timed in.", "Already timed in.", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            String formattedTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
                            model.setValueAt(formattedTime, i, 1);
                            model.setValueAt("Present", i, 3);
                            students[i].timeIn = formattedTime;
                            students[i].status = "Present";
                            JOptionPane.showMessageDialog(null, "Student timed in.", "Student timed in.", JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;
                    }
                }
            }
        });

        outButton.addActionListener(e -> {
            String studentSelect = list.getSelectedItem().toString();
            if (studentSelect.equals("Select Student:")) {
                JOptionPane.showMessageDialog(null, "Please select a student.", "Select a student.", JOptionPane.INFORMATION_MESSAGE);
            } else {
                boolean studentExists = false;
                for (int i = 0; i < model.getRowCount(); i++) {
                    Object value = model.getValueAt(i, 0);
                    if (value != null && value.toString().equals(studentSelect)) {
                        studentExists = true;
                        Object timeIn = model.getValueAt(i, 1);
                        Object timeOut = model.getValueAt(i, 2);

                        if (timeIn == null || timeIn.toString().equals("")) {
                            JOptionPane.showMessageDialog(null, "This student has not timed in yet.", "No time in record.", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }

                        if (timeOut != null && !timeOut.toString().equals("")) {
                            JOptionPane.showMessageDialog(null, "This student has already timed out.", "Already timed out.", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }

                        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm:ss a");
                        LocalTime timeInValue = LocalTime.parse(timeIn.toString(), timeFormat);
                        LocalTime timeOutValue = LocalTime.now();
                        String formattedOutTime = timeOutValue.format(timeFormat);

                        model.setValueAt(formattedOutTime, i, 2);

                        Duration duration = Duration.between(timeInValue, timeOutValue);
                        long hoursWorked = duration.toHours();
                        long minutesWorked = duration.toMinutesPart();
                        long secondsWorked = duration.toSecondsPart();

                        String resultHours = hoursWorked + " hours, " + minutesWorked + " minutes, " + secondsWorked + " seconds";
                        model.setValueAt(resultHours, i, 4);

                        String currentStatus;
                        if (hoursWorked > 8) {
                            currentStatus = "Absent";
                        } else {
                            currentStatus = "Present";
                        }

                        model.setValueAt(currentStatus, i, 3);
                        students[i].timeOut = formattedOutTime;
                        students[i].status = currentStatus;
                        students[i].hoursWorkedFormatted = resultHours;
                        students[i].completedHours += (duration.toSeconds() / 3600.0);

                        JOptionPane.showMessageDialog(null, "Student timed out.", "Student timed out.", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }

                if (!studentExists) {
                    JOptionPane.showMessageDialog(null, "This student has not timed in yet.", "No time in record.", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        main.add(content, BorderLayout.CENTER);
        root.add(main, BorderLayout.CENTER);
        setContentPane(root);
        refreshScreen();
    }

    void showAdminReports() {
    getContentPane().removeAll();
    
    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(BG);
    root.add(createAdminSidebar(), BorderLayout.WEST);

    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(Color.WHITE);

    JPanel header = new JPanel(new GridBagLayout());
    header.setBackground(NAVY);
    header.setPreferredSize(new Dimension(0, 140));

    JLabel title = new JLabel("WIMS ADMIN REPORT");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Urbanist", Font.BOLD, 28));
    header.add(title);

    Border headerBorder = BorderFactory.createLineBorder(Color.BLACK, 5);
    header.setBorder(headerBorder);
    main.add(header, BorderLayout.NORTH);

    JPanel content = new JPanel();
    content.setLayout(null);
    content.setBackground(Color.WHITE);

    JLabel studentName = new JLabel("Student Name:");
    studentName.setFont(new Font("Arial", Font.BOLD, 14));
    studentName.setBounds(30, 3, 300, 40);
    content.add(studentName);

    JLabel date = new JLabel("Date:");
    date.setFont(new Font("Arial", Font.BOLD, 14));
    date.setBounds(30, 30, 300, 40);
    content.add(date);

    JLabel time = new JLabel("Time:");
    time.setFont(new Font("Arial", Font.BOLD, 14));
    time.setBounds(30, 57, 300, 40);
    content.add(time);

    DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");
    JLabel currentDate = new JLabel(LocalDate.now().toString());
    currentDate.setFont(new Font("Arial", Font.BOLD, 14));
    currentDate.setBounds(700, 30, 300, 40);
    content.add(currentDate);

    JLabel currentTime = new JLabel();
    currentTime.setFont(new Font("Arial", Font.BOLD, 14));
    currentTime.setBounds(700, 57, 300, 40);
    content.add(currentTime);

    Timer timer = new Timer(1000, e -> currentTime.setText(LocalTime.now().format(format)));
    currentTime.setText(LocalTime.now().format(format));
    timer.start();

    String[] columnNames = {"Student Name", "Date", "Time", "Report Issue"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    for (Student s : students) {
        for (Report r : s.reports) {
            model.addRow(new Object[]{s.name, r.date, r.time, r.description});
        }
    }

    JTable table = new JTable(model);
    table.setFont(new Font("Arial", Font.PLAIN, 14));
    table.setRowHeight(35);
    table.setShowGrid(true);
    table.setGridColor(Color.BLACK);
    table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 17));

    JScrollPane scrollPane = new JScrollPane(table);
    content.add(scrollPane);

    content.addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentResized(java.awt.event.ComponentEvent e) {
            scrollPane.setBounds(30, 220, content.getWidth() - 60, content.getHeight() - 235);
        }
    });

    String[] studentsDropdown = new String[TOTAL_STUDENTS + 1];
    studentsDropdown[0] = "Select Student:";
    System.arraycopy(STUDENT_NAMES, 0, studentsDropdown, 1, TOTAL_STUDENTS);

    JComboBox<String> list = new JComboBox<>(studentsDropdown);
    list.setBackground(Color.WHITE);
    list.setFont(new Font("Arial", Font.BOLD, 14));
    list.setBounds(700, 7, 300, 30);
    content.add(list);

    JTextArea issue = new JTextArea("Type your report here...");
    issue.setFont(new Font("Arial", Font.PLAIN, 14));
    issue.setLineWrap(true);
    issue.setWrapStyleWord(true);
    issue.setForeground(Color.GRAY);

    issue.addFocusListener(new FocusListener() {
        @Override
        public void focusGained(FocusEvent e) {
            if (issue.getText().equals("Type your report here...")) {
                issue.setText("");
                issue.setForeground(Color.BLACK);
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (issue.getText().isEmpty()) {
                issue.setForeground(Color.GRAY);
                issue.setText("Type your report here...");
            }
        }
    });

    JScrollPane reportScrollPane = new JScrollPane(issue);
    reportScrollPane.setBounds(31, 92, 970, 95);
    content.add(reportScrollPane);

    JButton reportBtn = new JButton("REPORT");
    reportBtn.setBackground(new Color(0xAEC6CF));
    reportBtn.setFont(new Font("Arial", Font.BOLD, 14));
    reportBtn.setBounds(31, 185, 970, 30);
    reportBtn.setFocusable(false);
    content.add(reportBtn);

    reportBtn.addActionListener(e -> {
        String studentSelected = list.getSelectedItem().toString();
        String reportText = issue.getText().trim();

        if (studentSelected.equals("Select Student:")) {
            JOptionPane.showMessageDialog(null, "Please select a student.", "Select a student.", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (reportText.equals("") || reportText.equals("Type your report here...")) {
            JOptionPane.showMessageDialog(null, "Please write a report.", "Empty report.", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String reportDate = LocalDate.now().toString();
        String reportTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));

        for (Student s : students) {
            if (s.name.equals(studentSelected)) {
                s.reports.add(new Report(reportDate, reportTime, reportText));
                break;
            }
        }

        model.addRow(new Object[]{studentSelected, reportDate, reportTime, reportText});
        issue.setText("Type your report here...");
        issue.setForeground(Color.GRAY);
        list.setSelectedIndex(0);

        JOptionPane.showMessageDialog(null, "Report submitted.", "Report submitted.", JOptionPane.INFORMATION_MESSAGE);
    });

    main.add(content, BorderLayout.CENTER);
    root.add(main, BorderLayout.CENTER);
    setContentPane(root);
    refreshScreen();
}

JPanel createStudentHome() {
    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(BG);
    main.add(createHeader("Student Dashboard", "Overview of your work immersion progress"), BorderLayout.NORTH);

    JPanel body = new JPanel();
    body.setBackground(BG);
    body.setBorder(new EmptyBorder(25, 30, 25, 30));
    body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

    JPanel cards = new JPanel(new GridLayout(1, 3, 18, 0));
    cards.setBackground(BG);

    double hoursWorked = (currentStudent != null) ? currentStudent.completedHours : 0;
    double hoursLeft = (currentStudent != null) ? currentStudent.getRemainingHours() : REQUIRED_HOURS;
    String status = (currentStudent != null) ? currentStudent.status : "Absent";

    cards.add(createCard("HOURS WORKED", String.format("%.2f hrs", hoursWorked), GREEN));
    cards.add(createCard("STATUS TODAY", status, BLUE));
    cards.add(createCard("HOURS REMAINING", String.format("%.2f hrs", hoursLeft), ORANGE));

    body.add(cards);
    body.add(Box.createVerticalStrut(25));

    JPanel presentPanel = new JPanel();
    presentPanel.setLayout(new BorderLayout());
    presentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

    JLabel presentTitle = new JLabel("Classmates Present Today");
    presentTitle.setFont(new Font("Arial", Font.BOLD, 18));
    presentTitle.setForeground(TEXT);
    presentPanel.add(presentTitle, BorderLayout.NORTH);

    DefaultListModel<String> presentListModel = new DefaultListModel<>();
    for (Student s : students) {
        if (s.timeIn != null && !s.timeIn.isEmpty()) {
            presentListModel.addElement(s.name + " - Timed In: " + s.timeIn);
        }
    }

    if (presentListModel.isEmpty()) {
        presentListModel.addElement("No students have timed in today.");
    }

    JList<String> presentList = new JList<>(presentListModel);
    presentList.setFont(new Font("Arial", Font.PLAIN, 13));
    presentList.setFixedCellHeight(35);
    presentPanel.add(new JScrollPane(presentList), BorderLayout.CENTER);

    body.add(presentPanel);

    main.add(new JScrollPane(body, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);
    return main;
}

void showStudentTimeInOut() {
    getContentPane().removeAll();
    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(BG);
    root.add(createStudentSidebar(), BorderLayout.WEST);

    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(Color.WHITE);

    JPanel header = new JPanel(new GridBagLayout());
    header.setBackground(NAVY);
    header.setPreferredSize(new Dimension(0, 140));

    JLabel title = new JLabel("STUDENT TIME IN / TIME OUT");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Urbanist", Font.BOLD, 28));
    header.add(title);

    Border headerBorder = BorderFactory.createLineBorder(Color.BLACK, 5);
    header.setBorder(headerBorder);
    main.add(header, BorderLayout.NORTH);

    JPanel content = new JPanel();
    content.setLayout(null);
    content.setBackground(Color.WHITE);

    String displayName = (currentStudent != null) ? currentStudent.name : "Student";

    JLabel studentNameLabel = new JLabel("Student Name: " + displayName);
    studentNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
    studentNameLabel.setBounds(30, 3, 400, 40);
    content.add(studentNameLabel);

    JLabel dateLabel = new JLabel("Date:");
    dateLabel.setFont(new Font("Arial", Font.BOLD, 14));
    dateLabel.setBounds(30, 30, 300, 40);
    content.add(dateLabel);

    JLabel timeLabel = new JLabel("Time:");
    timeLabel.setFont(new Font("Arial", Font.BOLD, 14));
    timeLabel.setBounds(30, 57, 300, 40);
    content.add(timeLabel);

    DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");

    JLabel currentDate = new JLabel(LocalDate.now().toString());
    currentDate.setFont(new Font("Arial", Font.BOLD, 14));
    currentDate.setBounds(550, 30, 300, 40);
    content.add(currentDate);

    JLabel currentTime = new JLabel(LocalTime.now().format(format));
    currentTime.setFont(new Font("Arial", Font.BOLD, 14));
    currentTime.setBounds(550, 57, 300, 40);
    content.add(currentTime);

    Timer timer = new Timer(1000, e -> currentTime.setText(LocalTime.now().format(format)));
    timer.start();

    JButton inButton = new JButton("TIME IN");
    inButton.setBackground(new Color(0xAEC6CF));
    inButton.setFont(new Font("Arial", Font.BOLD, 14));
    inButton.setBounds(30, 95, 242, 30);
    inButton.setFocusable(false);
    content.add(inButton);

    JButton outButton = new JButton("TIME OUT");
    outButton.setBackground(new Color(0xAEC6CF));
    outButton.setFont(new Font("Arial", Font.BOLD, 14));
    outButton.setBounds(277, 95, 242, 30);
    outButton.setFocusable(false);
    content.add(outButton);

    String[] columnNames = {"Students", "Time In", "Time Out", "Status", "Hours Worked"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };

if (currentStudent != null) {

    if (LocalDate.now().toString().equals(currentStudent.attendanceDate)) {

        model.addRow(new Object[]{
            currentStudent.name,
            currentStudent.timeIn,
            currentStudent.timeOut,
            currentStudent.status,
            currentStudent.hoursWorkedFormatted
        });

    }
}

    JTable table = new JTable(model);
    table.setFont(new Font("Arial", Font.PLAIN, 14));
    table.setRowHeight(35);
    table.setShowGrid(true);
    table.setGridColor(Color.BLACK);
    table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 17));

    JScrollPane scrollPane = new JScrollPane(table);
    content.add(scrollPane);

    content.addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentResized(java.awt.event.ComponentEvent e) {
            scrollPane.setBounds(30, 135, content.getWidth() - 60, content.getHeight() - 150);
        }
    });
    inButton.addActionListener(e -> {
        if (currentStudent == null) return;
        if (currentStudent.timeIn != null && !currentStudent.timeIn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "You have already timed in today!", "Notice", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String formattedTime = LocalTime.now().format(format);
currentStudent.timeIn = formattedTime;
currentStudent.timeOut = "";
currentStudent.status = "Present";
currentStudent.attendanceDate = LocalDate.now().toString();

        model.setValueAt(formattedTime, 0, 1);
        model.setValueAt("Present", 0, 3);
        
        showStudentTimeInOut();

        JOptionPane.showMessageDialog(null, "Successfully Timed In at " + formattedTime, "Time In Saved", JOptionPane.INFORMATION_MESSAGE);
    });

    outButton.addActionListener(e -> {
        if (currentStudent == null) return;
        if (currentStudent.timeIn == null || currentStudent.timeIn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "You need to time-in first before you can time-out.", "Notice", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (currentStudent.timeOut != null && !currentStudent.timeOut.isEmpty()) {
            JOptionPane.showMessageDialog(null, "You have already timed out today!", "Notice", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        LocalTime timeInVal = LocalTime.parse(currentStudent.timeIn, format);
        LocalTime timeOutVal = LocalTime.now();
        String formattedOutTime = timeOutVal.format(format);

        Duration duration = Duration.between(timeInVal, timeOutVal);
        long h = duration.toHours();
        long m = duration.toMinutesPart();
        long s = duration.toSecondsPart();
        String resultHours = h + " hours, " + m + " minutes, " + s + " seconds";

        currentStudent.timeOut = formattedOutTime;
        currentStudent.hoursWorkedFormatted = resultHours;
        currentStudent.completedHours += (duration.toSeconds() / 3600.0);

        model.setValueAt(formattedOutTime, 0, 2);
        model.setValueAt(resultHours, 0, 4);

        JOptionPane.showMessageDialog(null, "Successfully Timed Out at " + formattedOutTime, "Time Out Saved", JOptionPane.INFORMATION_MESSAGE);
    });

    main.add(content, BorderLayout.CENTER);
    root.add(main, BorderLayout.CENTER);
    setContentPane(root);
    refreshScreen();
}

void showStudentReports() {
    getContentPane().removeAll();
    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(BG);
    root.add(createStudentSidebar(), BorderLayout.WEST);

    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(Color.WHITE);

    JPanel header = new JPanel(new GridBagLayout());
    header.setBackground(NAVY);
    header.setPreferredSize(new Dimension(0, 140));

    JLabel title = new JLabel("STUDENT SUBMIT REPORT");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Urbanist", Font.BOLD, 28));
    header.add(title);

    Border headerBorder = BorderFactory.createLineBorder(Color.BLACK, 5);
    header.setBorder(headerBorder);
    main.add(header, BorderLayout.NORTH);

    JPanel content = new JPanel();
    content.setLayout(null);
    content.setBackground(Color.WHITE);

    String displayName = (currentStudent != null) ? currentStudent.name : "Student";

    JLabel studentNameLabel = new JLabel("Student Name: " + displayName);
    studentNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
    studentNameLabel.setBounds(30, 3, 400, 40);
    content.add(studentNameLabel);

    JLabel dateLabel = new JLabel("Date:");
    dateLabel.setFont(new Font("Arial", Font.BOLD, 14));
    dateLabel.setBounds(30, 30, 300, 40);
    content.add(dateLabel);

    JLabel timeLabel = new JLabel("Time:");
    timeLabel.setFont(new Font("Arial", Font.BOLD, 14));
    timeLabel.setBounds(30, 57, 300, 40);
    content.add(timeLabel);

    DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");

    JLabel currentDate = new JLabel(LocalDate.now().toString());
    currentDate.setFont(new Font("Arial", Font.BOLD, 14));
    currentDate.setBounds(550, 30, 300, 40);
    content.add(currentDate);

    JLabel currentTime = new JLabel(LocalTime.now().format(format));
    currentTime.setFont(new Font("Arial", Font.BOLD, 14));
    currentTime.setBounds(550, 57, 300, 40);
    content.add(currentTime);

    Timer timer = new Timer(1000, e -> currentTime.setText(LocalTime.now().format(format)));
    timer.start();

    JTextArea issue = new JTextArea("Type your report here...");
    issue.setFont(new Font("Arial", Font.PLAIN, 14));
    issue.setLineWrap(true);
    issue.setWrapStyleWord(true);
    issue.setForeground(Color.GRAY);

    issue.addFocusListener(new FocusListener() {
        @Override
        public void focusGained(FocusEvent e) {
            if (issue.getText().equals("Type your report here...")) {
                issue.setText("");
                issue.setForeground(Color.BLACK);
            }
        }
        @Override
        public void focusLost(FocusEvent e) {
            if (issue.getText().isEmpty()) {
                issue.setForeground(Color.GRAY);
                issue.setText("Type your report here...");
            }
        }
    });

    JScrollPane reportScrollPane = new JScrollPane(issue);
    reportScrollPane.setBounds(31, 92, 970, 95);
    content.add(reportScrollPane);

    JButton reportBtn = new JButton("REPORT");
    reportBtn.setBackground(new Color(0xAEC6CF));
    reportBtn.setFont(new Font("Arial", Font.BOLD, 14));
    reportBtn.setBounds(31, 185, 970, 30);
    reportBtn.setFocusable(false);
    content.add(reportBtn);

    String[] columnNames = {"Date", "Time", "Report Issue"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };

    if (currentStudent != null) {
        for (Report r : currentStudent.reports) {
            model.addRow(new Object[]{r.date, r.time, r.description});
        }
    }

    JTable table = new JTable(model);
    table.setFont(new Font("Arial", Font.PLAIN, 14));
    table.setRowHeight(35);
    table.setShowGrid(true);
    table.setGridColor(Color.BLACK);
    table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 17));

    JScrollPane scrollPane = new JScrollPane(table);
    content.add(scrollPane);

    content.addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentResized(java.awt.event.ComponentEvent e) {
            scrollPane.setBounds(30, 225, content.getWidth() - 60, content.getHeight() - 240);
        }
    });

    reportBtn.addActionListener(e -> {
        if (currentStudent == null) return;

        String reportText = issue.getText().trim();
        if (reportText.equals("") || reportText.equals("Type your report here...")) {
            JOptionPane.showMessageDialog(null, "Type your report first before you submit.", "Empty Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String reportDate = LocalDate.now().toString();
        String reportTime = LocalTime.now().format(format);

        currentStudent.reports.add(new Report(reportDate, reportTime, reportText));

        model.addRow(new Object[]{reportDate, reportTime, reportText});
        issue.setText("Type your report here...");
        issue.setForeground(Color.GRAY);

        JOptionPane.showMessageDialog(null, "The report has already been sent to admin.", "Report Sent", JOptionPane.INFORMATION_MESSAGE);
    });

    main.add(content, BorderLayout.CENTER);
    root.add(main, BorderLayout.CENTER);
    setContentPane(root);
    refreshScreen();
}

   JPanel createStudentSidebar() {
    JPanel panel = new JPanel();
    panel.setPreferredSize(new Dimension(235, 760));
    panel.setBackground(NAVY);
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    JPanel logoPanel = new JPanel();
    logoPanel.setOpaque(false);
    logoPanel.setBorder(new EmptyBorder(25, 20, 25, 15));
    logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));

    JLabel logo = new JLabel("STUDENT PANEL");
    logo.setForeground(Color.WHITE);
    logo.setFont(new Font("Arial", Font.BOLD, 20));

    JLabel sub = new JLabel("WORK IMMERSION MONITORING SYSTEM");
    sub.setForeground(new Color(165, 185, 215));
    sub.setFont(new Font("Arial", Font.PLAIN, 10));

    logoPanel.add(logo);
    logoPanel.add(Box.createVerticalStrut(4));
    logoPanel.add(sub);
    panel.add(logoPanel);

    panel.add(createSideButton("Dashboard", e -> showStudentDashboard()));
    panel.add(createSideButton("Time In / Time Out", e -> showStudentTimeInOut()));
    panel.add(createSideButton("Reports", e -> showStudentReports()));

    panel.add(Box.createVerticalGlue());
    JButton logout = createSideButton("Log Out", e -> logout());
    panel.add(logout);
    panel.add(Box.createVerticalStrut(15));

    return panel;
}

    void showStudentDashboard() {
        getContentPane().removeAll();
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);

        JPanel sidebar = createStudentSidebar();
        JPanel content = createStudentHome();

        root.add(sidebar, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        refreshScreen();
    }

    void logout() {
    int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to log out?",
        "Log Out",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        showLogin();
    }
}

    JPanel createHeader(String title, String subtitle) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setBorder(new EmptyBorder(22, 30, 22, 30));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(TEXT);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(MUTED);

        text.add(titleLabel);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitleLabel);

        header.add(text, BorderLayout.WEST);

        JLabel date = new JLabel(getCurrentDate());
        date.setFont(new Font("Arial", Font.PLAIN, 13));
        date.setForeground(MUTED);
        header.add(date, BorderLayout.EAST);

        return header;
    }

    JButton createSideButton(String text, ActionListener action) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(220, 48));
        button.setPreferredSize(new Dimension(220, 48));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(0, 25, 0, 10));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setForeground(new Color(215, 225, 240));
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.addActionListener(action);

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setOpaque(true);
                button.setBackground(new Color(35, 55, 85));
            }

            public void mouseExited(MouseEvent e) {
                button.setOpaque(false);
            }
        });

        return button;
    }

    JPanel createCard(String title, String value, Color accent) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(MUTED);
        top.add(titleLabel, BorderLayout.WEST);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 30));
        valueLabel.setForeground(TEXT);

        card.add(top, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    DefaultTableModel createModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setGridColor(BORDER);
        table.setSelectionBackground(LIGHT_BLUE);
        table.setSelectionForeground(TEXT);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 42));
        return table;
    }

    JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(new EmptyBorder(11, 20, 11, 20));
        return button;
    }

    int getPresentToday() {
        int count = 0;
        for (Student s : students) {
            if (!s.timeIn.isEmpty()) {
                count++;
            }
        }
        return count;
    }

    int getCompletedStudents() {
        int count = 0;
        for (Student s : students) {
            if (s.completedHours >= REQUIRED_HOURS) {
                count++;
            }
        }
        return count;
    }

    void refreshScreen() {
        getContentPane().revalidate();
        getContentPane().repaint();
    }

    String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Work Immersion Monitoring System", JOptionPane.INFORMATION_MESSAGE);
    }
}