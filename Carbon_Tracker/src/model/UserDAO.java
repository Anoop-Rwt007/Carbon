package model;
import java.sql.*;

public class UserDAO {

    public boolean register(User u){
        try{
            Connection c=DBConnection.getConnection();
            PreparedStatement ps=c.prepareStatement(
                    "insert into users values(null,?,?)");
            ps.setString(1,u.getU());
            ps.setString(2,u.getP());
            ps.executeUpdate();
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public boolean login(User u){
        try{
            Connection c=DBConnection.getConnection();
            PreparedStatement ps=c.prepareStatement(
                    "select * from users where username=? and password=?");
            ps.setString(1,u.getU());
            ps.setString(2,u.getP());
            return ps.executeQuery().next();
        }catch(Exception e){
            return false;
        }
    }
}