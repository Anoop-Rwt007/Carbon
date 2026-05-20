
package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginView extends JFrame {

    public JTextField user = new JTextField();
    public JPasswordField pass = new JPasswordField();

    public JButton login = new JButton("LOGIN");
    public JButton register = new JButton("REGISTER");

    public LoginView() {

        setTitle("Carbon Tracker");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridLayout(1,2));

        JPanel left = new JPanel();
        left.setBackground(Theme.BG);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(100,60,100,60));

        JLabel logo = new JLabel("🌍");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));

        JLabel title = new JLabel("CARBON TRACKER");
        title.setForeground(Color.WHITE);
        title.setFont(Theme.TITLE);

        JLabel text = new JLabel("<html>Monitor your environmental impact with smart analytics and beautiful dashboards.</html>");
        text.setForeground(new Color(180,180,180));
        text.setFont(Theme.SUBTITLE);

        left.add(logo);
        left.add(Box.createVerticalStrut(20));
        left.add(title);
        left.add(Box.createVerticalStrut(15));
        left.add(text);

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(new Color(226,232,240));

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350,420));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(35,35,35,35));

        JLabel loginTitle = new JLabel("Welcome Back");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JLabel sub = new JLabel("Login to continue");
        sub.setForeground(Color.GRAY);

        styleField(user);
        styleField(pass);

        styleButton(login, Theme.PRIMARY);
        styleButton(register, Theme.SECONDARY);

        card.add(loginTitle);
        card.add(Box.createVerticalStrut(5));
        card.add(sub);
        card.add(Box.createVerticalStrut(30));

        card.add(new JLabel("Username"));
        card.add(Box.createVerticalStrut(8));
        card.add(user);

        card.add(Box.createVerticalStrut(20));

        card.add(new JLabel("Password"));
        card.add(Box.createVerticalStrut(8));
        card.add(pass);

        card.add(Box.createVerticalStrut(30));
        card.add(login);

        card.add(Box.createVerticalStrut(15));
        card.add(register);

        right.add(card);

        root.add(left);
        root.add(right);

        add(root);
        setVisible(true);
    }

    private void styleField(JTextField field){
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE,45));
        field.setBackground(new Color(248,250,252));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203,213,225)),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));
    }

    private void styleButton(JButton btn, Color color){
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(Theme.BUTTON);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE,45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
