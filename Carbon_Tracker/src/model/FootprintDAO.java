package model;

import java.sql.*;

public class FootprintDAO {

    // 🔥 SAVE DATA (FINAL CORRECT VERSION)
    public void save(String user, Footprint f){

        try{
            Connection c = DBConnection.getConnection();

            if(c == null){
                System.out.println("❌ DB Connection Failed");
                return;
            }

            // DEBUG
            System.out.println("Saving data for user: " + user);

            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO footprint(username,transport,electricity,food,gas,waste,tCarbon,eCarbon,fCarbon,gasCarbon,wasteCarbon,total) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)"
            );

            // USER
            ps.setString(1, user);

            // INPUT VALUES
            ps.setFloat(2, f.getT());
            ps.setFloat(3, f.getE());
            ps.setFloat(4, f.getF());
            ps.setFloat(5, f.getGas());
            ps.setFloat(6, f.getWaste());

            // CALCULATED CARBON
            ps.setFloat(7, f.getTC());
            ps.setFloat(8, f.getEC());
            ps.setFloat(9, f.getFC());
            ps.setFloat(10, f.getGasC());
            ps.setFloat(11, f.getWasteC());

            // TOTAL
            ps.setFloat(12, f.getTotal());

            int rows = ps.executeUpdate();

            System.out.println("✅ Rows inserted: " + rows);

        }catch(Exception e){
            System.out.println("❌ ERROR while saving footprint");
            e.printStackTrace();
        }
    }

    // 🔥 GET HISTORY
    public ResultSet getAll(String user){

        try{
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                    "SELECT * FROM footprint WHERE username=? ORDER BY id DESC"
            );

            ps.setString(1, user);

            return ps.executeQuery();

        }catch(Exception e){
            System.out.println("❌ ERROR fetching history");
            e.printStackTrace();
            return null;
        }
    }
}