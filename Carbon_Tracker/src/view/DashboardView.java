//
//package view;
//
//import javax.swing.*;
//import javax.swing.border.EmptyBorder;
//import java.awt.*;
//
//public class DashboardView extends JFrame {
//
//    public JTextField t = new JTextField();
//    public JTextField e = new JTextField();
//    public JTextField f = new JTextField();
//    public JTextField gas = new JTextField();
//    public JTextField waste = new JTextField();
//
//    public JButton calc = new JButton("Calculate");
//    public JButton history = new JButton("History");
//    public JButton chart = new JButton("Charts");
//    public JButton analytics = new JButton("Analytics");
//    public JButton logout = new JButton("Logout");
//
//    public DashboardView() {
//
//        setTitle("Carbon Tracker Dashboard");
//        setSize(1200,700);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        JPanel root = new JPanel(new BorderLayout());
//
//        JPanel sidebar = new JPanel();
//        sidebar.setPreferredSize(new Dimension(230,700));
//        sidebar.setBackground(Theme.BG);
//        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
//        sidebar.setBorder(new EmptyBorder(30,20,30,20));
//
//        JLabel app = new JLabel("🌍 Carbon Tracker");
//        app.setForeground(Color.WHITE);
//        app.setFont(new Font("Segoe UI", Font.BOLD, 20));
//
//        sidebar.add(app);
//        sidebar.add(Box.createVerticalStrut(40));
//
//        addMenuButton(sidebar, calc);
//        addMenuButton(sidebar, history);
//        addMenuButton(sidebar, chart);
//        addMenuButton(sidebar, analytics);
//        addMenuButton(sidebar, logout);
//
//        JPanel main = new JPanel(new BorderLayout());
//        main.setBackground(new Color(241,245,249));
//
//        JPanel top = new JPanel(new BorderLayout());
//        top.setBackground(Color.WHITE);
//        top.setBorder(new EmptyBorder(20,25,20,25));
//
//        JLabel title = new JLabel("Dashboard");
//        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
//
//        JLabel sub = new JLabel("Track and reduce your carbon footprint");
//        sub.setForeground(Color.GRAY);
//
//        JPanel txt = new JPanel();
//        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
//        txt.setBackground(Color.WHITE);
//        txt.add(title);
//        txt.add(sub);
//
//        top.add(txt, BorderLayout.WEST);
//
//        JPanel formCard = new JPanel(new GridLayout(5,2,20,20));
//        formCard.setBackground(Color.WHITE);
//        formCard.setBorder(new EmptyBorder(30,30,30,30));
//
//        addField(formCard, "Transport (km/day)", t);
//        addField(formCard, "Electricity (kWh/day)", e);
//        addField(formCard, "Food (meals/day)", f);
//        addField(formCard, "LPG Gas (cylinder/month)", gas);
//        addField(formCard, "Waste (kg/day)", waste);
//
//        JPanel wrapper = new JPanel(new BorderLayout());
//        wrapper.setBackground(new Color(241,245,249));
//        wrapper.setBorder(new EmptyBorder(25,25,25,25));
//        wrapper.add(formCard, BorderLayout.CENTER);
//
//        main.add(top, BorderLayout.NORTH);
//        main.add(wrapper, BorderLayout.CENTER);
//
//        root.add(sidebar, BorderLayout.WEST);
//        root.add(main, BorderLayout.CENTER);
//
//        add(root);
//        setVisible(true);
//    }
//
//    private void addField(JPanel panel, String text, JTextField field){
//
//        JLabel label = new JLabel(text);
//        label.setFont(Theme.LABEL);
//
//        field.setFont(Theme.LABEL);
//        field.setBackground(new Color(248,250,252));
//        field.setBorder(BorderFactory.createCompoundBorder(
//                BorderFactory.createLineBorder(new Color(203,213,225)),
//                BorderFactory.createEmptyBorder(10,10,10,10)
//        ));
//
//        panel.add(label);
//        panel.add(field);
//    }
//
//    private void addMenuButton(JPanel panel, JButton btn){
//
//        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE,45));
//        btn.setBackground(Theme.CARD);
//        btn.setForeground(Color.WHITE);
//        btn.setFont(Theme.BUTTON);
//        btn.setFocusPainted(false);
//        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
//
//        panel.add(btn);
//        panel.add(Box.createVerticalStrut(15));
//    }
//}
package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DashboardView extends JFrame {

    public JButton dashboard = new JButton("Dashboard");
    public JButton calculate = new JButton("Calculate");
    public JButton history = new JButton("History");
    public JButton chart = new JButton("Charts");
    public JButton analytics = new JButton("Analytics");
    public JButton logout = new JButton("Logout");

    public JTextField transport = new JTextField();
    public JTextField electricity = new JTextField();
    public JTextField food = new JTextField();
    public JTextField gas = new JTextField();
    public JTextField waste = new JTextField();

    public DashboardView() {

        setTitle("Carbon Tracker Dashboard");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241,245,249));

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(240, 800));
        sidebar.setBackground(new Color(15,23,42));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30,20,30,20));

        JLabel logo = new JLabel("🌍 Carbon Tracker");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JLabel sub = new JLabel("Eco Analytics System");
        sub.setForeground(new Color(180,180,180));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(sub);
        sidebar.add(Box.createVerticalStrut(40));

        styleMenuButton(dashboard);
        styleMenuButton(calculate);
        styleMenuButton(history);
        styleMenuButton(chart);
        styleMenuButton(analytics);
        styleMenuButton(logout);

        sidebar.add(dashboard);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(calculate);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(history);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(chart);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(analytics);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(logout);

        // ================= MAIN PANEL =================

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(241,245,249));

        // ================= TOP NAVBAR =================

        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(Color.WHITE);
        topbar.setBorder(new EmptyBorder(20,30,20,30));

        JPanel leftTop = new JPanel();
        leftTop.setBackground(Color.WHITE);
        leftTop.setLayout(new BoxLayout(leftTop, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel desc = new JLabel("Track and reduce your carbon footprint intelligently");
        desc.setForeground(Color.GRAY);

        leftTop.add(title);
        leftTop.add(desc);

        topbar.add(leftTop, BorderLayout.WEST);

        // ================= CENTER CONTENT =================

        JPanel content = new JPanel();
        content.setBackground(new Color(241,245,249));
        content.setLayout(new BorderLayout());
        content.setBorder(new EmptyBorder(25,25,25,25));

        // ================= STATISTICS CARDS =================

        JPanel stats = new JPanel(new GridLayout(1,4,20,20));
        stats.setBackground(new Color(241,245,249));

        stats.add(createCard("2.4 Tons", "Monthly Emission", new Color(34,197,94)));
        stats.add(createCard("78%", "Eco Efficiency", new Color(59,130,246)));
        stats.add(createCard("12", "Trees Needed", new Color(245,158,11)));
        stats.add(createCard("-18%", "Reduction", new Color(239,68,68)));

        // ================= LOWER SECTION =================

        JPanel lower = new JPanel(new GridLayout(1,2,20,20));
        lower.setBackground(new Color(241,245,249));

        // INPUT PANEL

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setLayout(new GridLayout(6,2,15,15));
        inputPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(230,230,230)),
                new EmptyBorder(25,25,25,25)
        ));

        addField(inputPanel, "Transport (km/day)", transport);
        addField(inputPanel, "Electricity (kWh/day)", electricity);
        addField(inputPanel, "Food (meals/day)", food);
        addField(inputPanel, "Gas Usage", gas);
        addField(inputPanel, "Waste Generated", waste);

        JButton calculateBtn = new JButton("Calculate Carbon Footprint");
        calculateBtn.setBackground(new Color(34,197,94));
        calculateBtn.setForeground(Color.WHITE);
        calculateBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        calculateBtn.setFocusPainted(false);

        inputPanel.add(new JLabel());
        inputPanel.add(calculateBtn);

        // ANALYTICS PANEL

        JPanel analyticsPanel = new JPanel(new BorderLayout());
        analyticsPanel.setBackground(Color.WHITE);
        analyticsPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(230,230,230)),
                new EmptyBorder(25,25,25,25)
        ));

        JLabel analyticsTitle = new JLabel("Analytics Overview");
        analyticsTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JTextArea analyticsText = new JTextArea();
        analyticsText.setEditable(false);
        analyticsText.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        analyticsText.setBackground(Color.WHITE);
        analyticsText.setText(
                "• Your transport emissions are higher than average\n\n" +
                        "• Electricity usage increased by 12% this month\n\n" +
                        "• Suggested Improvement:\nUse public transport twice a week\n\n" +
                        "• Eco Score: GOOD\n\n" +
                        "• Predicted Monthly Reduction: 18%"
        );

        analyticsPanel.add(analyticsTitle, BorderLayout.NORTH);
        analyticsPanel.add(analyticsText, BorderLayout.CENTER);

        lower.add(inputPanel);
        lower.add(analyticsPanel);

        content.add(stats, BorderLayout.NORTH);
        content.add(lower, BorderLayout.CENTER);

        main.add(topbar, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);

        root.add(sidebar, BorderLayout.WEST);
        root.add(main, BorderLayout.CENTER);

        add(root);
        setVisible(true);
    }

    // ================= CARD =================

    private JPanel createCard(String value, String title, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(230,230,230)),
                new EmptyBorder(25,25,25,25)
        ));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 30));
        val.setForeground(color);

        JLabel txt = new JLabel(title);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setForeground(Color.GRAY);

        card.add(val);
        card.add(Box.createVerticalStrut(10));
        card.add(txt);

        return card;
    }

    // ================= FIELD =================

    private void addField(JPanel panel, String text, JTextField field) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220)),
                new EmptyBorder(10,10,10,10)
        ));

        panel.add(label);
        panel.add(field);
    }

    // ================= MENU BUTTON =================

    private void styleMenuButton(JButton btn) {

        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setBackground(new Color(30,41,59));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10,15,10,15));
    }
}
