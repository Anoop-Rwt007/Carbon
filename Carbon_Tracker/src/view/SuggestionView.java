package view;

import javax.swing.*;
import java.awt.*;
import model.Footprint;

public class SuggestionView extends JFrame {

    public SuggestionView(Footprint fp){

        setTitle("Carbon Footprint Report");
        setSize(850,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        float total = Math.round(fp.getTotal() * 100) / 100f;

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241,245,249));

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15,23,42));
        header.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));

        JPanel headerText = new JPanel();
        headerText.setBackground(new Color(15,23,42));
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("🌍 Carbon Emission Report");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));

        JLabel sub = new JLabel(
                "Smart environmental impact analysis"
        );

        sub.setForeground(new Color(180,180,180));

        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        headerText.add(title);
        headerText.add(Box.createVerticalStrut(5));
        headerText.add(sub);

        header.add(headerText, BorderLayout.WEST);

        // ================= MAIN CONTENT =================

        JPanel content = new JPanel();
        content.setBackground(new Color(241,245,249));
        content.setLayout(new BorderLayout());
        content.setBorder(BorderFactory.createEmptyBorder(
                25,25,25,25
        ));

        // ================= TOP CARDS =================

        JPanel cards = new JPanel(new GridLayout(1,3,20,20));
        cards.setBackground(new Color(241,245,249));

        cards.add(createCard(
                "Total Emission",
                total + " kg/day",
                new Color(34,197,94)
        ));

        cards.add(createCard(
                "Eco Score",
                total < 80 ? "Excellent" :
                        total < 150 ? "Moderate" : "High",
                new Color(59,130,246)
        ));

        cards.add(createCard(
                "Environmental Status",
                total < 80 ? "SAFE" :
                        total < 150 ? "WARNING" : "CRITICAL",
                new Color(239,68,68)
        ));

        // ================= REPORT PANEL =================

        JPanel reportPanel = new JPanel(new BorderLayout());

        reportPanel.setBackground(Color.WHITE);

        reportPanel.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                        new Color(220,220,220)
                ),

                BorderFactory.createEmptyBorder(
                        25,25,25,25
                )
        ));

        JLabel reportTitle = new JLabel("Detailed Environmental Analysis");

        reportTitle.setFont(new Font(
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

        msg.append("📊 EMISSION BREAKDOWN\n\n");

        msg.append("🚗 Transport: ")
                .append(fp.getTC())
                .append("\n");

        msg.append("💡 Electricity: ")
                .append(fp.getEC())
                .append("\n");

        msg.append("🍽 Food: ")
                .append(fp.getFC())
                .append("\n");

        msg.append("🔥 Gas Usage: ")
                .append(fp.getGasC())
                .append("\n");

        msg.append("🗑 Waste Production: ")
                .append(fp.getWasteC())
                .append("\n\n");

        msg.append("💡 PERSONALIZED RECOMMENDATIONS\n\n");

        if(fp.getTC() > 30)
            msg.append("• Reduce private vehicle usage and prefer public transport.\n\n");

        if(fp.getEC() > 30)
            msg.append("• Optimize electricity usage and switch to energy-efficient appliances.\n\n");

        if(fp.getFC() > 20)
            msg.append("• Include more plant-based meals to reduce food emissions.\n\n");

        if(fp.getGasC() > 20)
            msg.append("• Minimize unnecessary LPG gas consumption.\n\n");

        if(fp.getWasteC() > 10)
            msg.append("• Improve waste management and recycling habits.\n\n");

        msg.append("🌱 GENERAL ECO TIPS\n\n");

        msg.append("• Use renewable energy where possible.\n");
        msg.append("• Save water and electricity daily.\n");
        msg.append("• Avoid single-use plastics.\n");
        msg.append("• Walk or cycle for short distances.\n");
        msg.append("• Support eco-friendly products.\n\n");

        msg.append("📈 FINAL STATUS\n\n");

        if(total < 80)
            msg.append("✅ Excellent environmental performance.");
        else if(total < 150)
            msg.append("⚠ Moderate environmental impact detected.");
        else
            msg.append("🚨 High carbon footprint detected. Immediate improvements recommended.");

        area.setText(msg.toString());

        JScrollPane scroll = new JScrollPane(area);

        scroll.setBorder(BorderFactory.createEmptyBorder());

        reportPanel.add(reportTitle, BorderLayout.NORTH);
        reportPanel.add(scroll, BorderLayout.CENTER);

        content.add(cards, BorderLayout.NORTH);
        content.add(reportPanel, BorderLayout.CENTER);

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

        card.setBackground(Color.WHITE);

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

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