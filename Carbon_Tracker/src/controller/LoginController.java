package controller;
import view.*; import model.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginController implements ActionListener{

    LoginView v; UserDAO dao=new UserDAO();

    public LoginController(LoginView v){
        this.v=v;
        v.login.addActionListener(this);
        v.register.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==v.login){
            User u=new User(v.user.getText(),
                    String.valueOf(v.pass.getPassword()));

            if(dao.login(u)){
                Session.setUser(u.getU());
                v.dispose();
                new DashboardController(new DashboardView());
            }else JOptionPane.showMessageDialog(v,"Invalid");
        }

        if(e.getSource()==v.register){
            v.dispose();
            new RegisterController(new RegisterView());
        }
    }
}