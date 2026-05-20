package view;

import javax.swing.*;
import java.awt.*;

public class RegisterView extends JFrame {

    public JTextField user=new JTextField();
    public JPasswordField pass=new JPasswordField();

    public JButton submit=new JButton("Register");
    public JButton back=new JButton("Back");

    public RegisterView(){

        setTitle("Create Account");
        setSize(400,350);
        setLocationRelativeTo(null);

        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(6,1,10,10));
        panel.setBackground(new Color(236,240,241));
        panel.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        JLabel title=new JLabel("📝 Create Account",JLabel.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,18));

        submit.setBackground(new Color(46,204,113));
        submit.setForeground(Color.WHITE);

        back.setBackground(new Color(231,76,60));
        back.setForeground(Color.WHITE);

        panel.add(title);
        panel.add(user);
        panel.add(pass);
        panel.add(submit);
        panel.add(back);

        add(panel);
        setVisible(true);
    }
}