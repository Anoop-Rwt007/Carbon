package controller;
import view.*; import model.*;
import java.awt.event.*;
import javax.swing.*;

public class RegisterController implements ActionListener{

    RegisterView v; UserDAO dao=new UserDAO();

    public RegisterController(RegisterView v){
        this.v=v;
        v.submit.addActionListener(this);
        v.back.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==v.submit){
            User u=new User(v.user.getText(),
                    String.valueOf(v.pass.getPassword()));

            if(dao.register(u)){
                JOptionPane.showMessageDialog(v,"Registered");
                v.dispose();
                new LoginController(new LoginView());
            }
        }

        if(e.getSource()==v.back){
            v.dispose();
            new LoginController(new LoginView());
        }
    }
}