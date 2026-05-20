package view;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AnalyticsView extends JFrame {

    public AnalyticsView(ResultSet rs){

        setTitle("Carbon Tracker Analytics");
        setSize(1000,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241,245,249));

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(15,23,42));

        header.setBorder(BorderFactory.createEmptyBorder(
                25,30,25,30
        ));

        JPanel headerText = new JPanel();

        headerText.setBackground(new Color(15,23,42));

        headerText.setLayout(new BoxLayout(
                headerText,
                BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel(
                "📈 Carbon Analytics Dashboard"
        );

        title.setForeground(Color.WHITE);

        title.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                30
        ));

        JLabel sub = new JLabel(
                "Smart environmental insights and analytics"
        );

        sub.setForeground(new Color(180,180,180));

        sub.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        headerText.add(title);
        headerText.add(Box.createVerticalStrut(5));
        headerText.add(sub);

        header.add(headerText, BorderLayout.WEST);

        // ================= DATA CALCULATION =================

        float totalSum = 0;
        int count = 0;
        float max = 0;

        try{

            while(rs.next()){

                float total = rs.getFloat("total");

                totalSum += total;

                count++;

                if(total > max)
                    max = total;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        float avg = (count == 0)
                ? 0
                : totalSum / count;

        avg = Math.round(avg * 100) / 100f;

        max = Math.round(max * 100) / 100f;

        // ================= CONTENT =================

        JPanel content = new JPanel(new BorderLayout());

        content.setBackground(new Color(241,245,249));

        content.setBorder(BorderFactory.createEmptyBorder(
                25,25,25,25
        ));

        // ================= KPI CARDS =================

        JPanel cards = new JPanel(
                new GridLayout(1,4,20,20)
        );

        cards.setBackground(new Color(241,245,249));

        cards.add(createCard(
                "Records",
                String.valueOf(count),
                new Color(59,130,246)
        ));

        cards.add(createCard(
                "Average Emission",
                avg + " kg",
                new Color(34,197,94)
        ));

        cards.add(createCard(
                "Highest Emission",
                max + " kg",
                new Color(239,68,68)
        ));

        cards.add(createCard(
                "Environmental Status",
                avg < 80 ? "GOOD" :
                        avg < 150 ? "MODERATE" : "CRITICAL",
                new Color(245,158,11)
        ));

        // ================= INSIGHTS PANEL =================

        JPanel insightPanel = new JPanel(new BorderLayout());

        insightPanel.setBackground(Color.WHITE);

        insightPanel.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                        new Color(220,220,220)
                ),

                BorderFactory.createEmptyBorder(
                        25,25,25,25
                )
        ));

        JLabel insightTitle = new JLabel(
                "Environmental Insights"
        );

        insightTitle.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                24
        ));

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setLineWrap(true);

        area.setWrapStyleWord(true);

        area.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                15
        ));

        area.setBackground(Color.WHITE);

        StringBuilder msg = new StringBuilder();

        msg.append("📊 ANALYTICS SUMMARY\n\n");

        msg.append("• Total tracking records: ")
                .append(count)
                .append("\n\n");

        msg.append("• Average carbon footprint: ")
                .append(avg)
                .append(" kg CO₂/day\n\n");

        msg.append("• Highest recorded footprint: ")
                .append(max)
                .append(" kg CO₂\n\n");

        msg.append("🌱 RECOMMENDATIONS\n\n");

        msg.append("• Monitor your emissions regularly.\n\n");

        msg.append("• Reduce high-emission activities.\n\n");

        msg.append("• Use energy-efficient appliances.\n\n");

        msg.append("• Prefer eco-friendly transportation.\n\n");

        msg.append("• Reduce unnecessary electricity usage.\n\n");

        msg.append("📈 PERFORMANCE STATUS\n\n");

        if(avg < 80){

            msg.append(
                    "✅ Excellent environmental performance detected."
            );

        }else if(avg < 150){

            msg.append(
                    "⚠ Moderate emissions detected. Improvements recommended."
            );

        }else{

            msg.append(
                    "🚨 High emissions detected. Immediate action recommended."
            );
        }

        area.setText(msg.toString());

        JScrollPane scroll = new JScrollPane(area);

        scroll.setBorder(BorderFactory.createEmptyBorder());

        insightPanel.add(insightTitle, BorderLayout.NORTH);

        insightPanel.add(scroll, BorderLayout.CENTER);

        // ================= FOOTER =================

        JPanel footer = new JPanel(new FlowLayout(
                FlowLayout.RIGHT
        ));

        footer.setBackground(new Color(241,245,249));

        JLabel footerText = new JLabel(
                "Carbon Tracker Analytics System"
        );

        footerText.setForeground(Color.GRAY);

        footerText.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                13
        ));

        footer.add(footerText);

        // ================= CONTENT ADD =================

        content.add(cards, BorderLayout.NORTH);

        content.add(insightPanel, BorderLayout.CENTER);

        content.add(footer, BorderLayout.SOUTH);

        // ================= ROOT =================

        root.add(header, BorderLayout.NORTH);

        root.add(content, BorderLayout.CENTER);

        add(root);

        setVisible(true);
    }

    // ================= CARD =================

    private JPanel createCard(
            String title,
            String value,
            Color color
    ){

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(
                card,
                BoxLayout.Y_AXIS
        ));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                        new Color(220,220,220)
                ),

                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        ));

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                28
        ));

        valueLabel.setForeground(color);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                15
        ));

        titleLabel.setForeground(Color.GRAY);

        card.add(valueLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(titleLabel);

        return card;
    }
}