package view;

import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;
import java.awt.*;

public class HistoryView extends JFrame {

    public HistoryView(ResultSet rs){

        setTitle("Carbon Tracker - History");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241,245,249));

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15,23,42));
        header.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));

        JLabel title = new JLabel("📊 Carbon Footprint History");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel sub = new JLabel("View your previous emission records");
        sub.setForeground(new Color(180,180,180));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(new Color(15,23,42));
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(sub);

        header.add(textPanel, BorderLayout.WEST);

        // ================= TABLE =================

        String col[] = {
                "ID",
                "Transport",
                "Electricity",
                "Food",
                "Gas",
                "Waste",
                "Total",
                "Category"
        };

        DefaultTableModel model = new DefaultTableModel(col,0);

        try{

            while(rs.next()){

                float total = rs.getFloat("total");

                String category;

                if(total < 80)
                    category = "Low";
                else if(total < 150)
                    category = "Medium";
                else
                    category = "High";

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getFloat("transport"),
                        rs.getFloat("electricity"),
                        rs.getFloat("food"),
                        rs.getFloat("gas"),
                        rs.getFloat("waste"),
                        total,
                        category
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        JTable table = new JTable(model);

        // ================= TABLE DESIGN =================

        table.setRowHeight(35);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(
                new Color(30,41,59)
        );

        table.getTableHeader().setForeground(Color.WHITE);

        table.setSelectionBackground(
                new Color(59,130,246)
        );

        table.setGridColor(new Color(230,230,230));

        table.setShowVerticalLines(false);

        table.setIntercellSpacing(new Dimension(0,1));

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(JLabel.CENTER);

        for(int i=0; i<table.getColumnCount(); i++){
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel tableCard = new JPanel(new BorderLayout());

        tableCard.setBackground(Color.WHITE);

        tableCard.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                        new Color(220,220,220)
                ),

                BorderFactory.createEmptyBorder(
                        15,15,15,15
                )
        ));

        tableCard.add(scroll, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());

        wrapper.setBackground(new Color(241,245,249));

        wrapper.setBorder(BorderFactory.createEmptyBorder(
                25,25,25,25
        ));

        wrapper.add(tableCard, BorderLayout.CENTER);

        // ================= ROOT =================

        root.add(header, BorderLayout.NORTH);
        root.add(wrapper, BorderLayout.CENTER);

        add(root);

        setVisible(true);
    }
}