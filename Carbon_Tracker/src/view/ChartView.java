package view;

import javax.swing.*;
import java.awt.*;

import org.jfree.chart.*;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

import model.Footprint;

public class ChartView extends JFrame {

    public ChartView(Footprint f){

        setTitle("Carbon Analytics Dashboard");

        setSize(1100,700);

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

        JPanel textPanel = new JPanel();

        textPanel.setBackground(new Color(15,23,42));

        textPanel.setLayout(new BoxLayout(
                textPanel,
                BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel(
                "📊 Carbon Emission Analytics"
        );

        title.setForeground(Color.WHITE);

        title.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                30
        ));

        JLabel sub = new JLabel(
                "Professional environmental impact visualization"
        );

        sub.setForeground(new Color(180,180,180));

        sub.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        textPanel.add(title);

        textPanel.add(Box.createVerticalStrut(5));

        textPanel.add(sub);

        header.add(textPanel, BorderLayout.WEST);

        // ================= DATASET =================

        DefaultCategoryDataset dataset =
                new DefaultCategoryDataset();

        dataset.setValue(
                f.getTC(),
                "CO₂",
                "Transport"
        );

        dataset.setValue(
                f.getEC(),
                "CO₂",
                "Electricity"
        );

        dataset.setValue(
                f.getFC(),
                "CO₂",
                "Food"
        );

        dataset.setValue(
                f.getGasC(),
                "CO₂",
                "Gas"
        );

        dataset.setValue(
                f.getWasteC(),
                "CO₂",
                "Waste"
        );

        // ================= CHART =================

        JFreeChart chart = ChartFactory.createBarChart(

                "Carbon Emission Breakdown",

                "Emission Source",

                "CO₂ Emission (kg)",

                dataset
        );

        // ================= MODERN CHART DESIGN =================

        chart.setBackgroundPaint(Color.WHITE);

        chart.setAntiAlias(true);

        chart.getTitle().setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );

        chart.getTitle().setPaint(
                new Color(15,23,42)
        );

        CategoryPlot plot = chart.getCategoryPlot();

        plot.setBackgroundPaint(Color.WHITE);

        plot.setOutlineVisible(false);

        plot.setRangeGridlinePaint(
                new Color(230,230,230)
        );

        plot.setRangeGridlinesVisible(true);

        plot.setDomainGridlinesVisible(false);

        // ================= BAR DESIGN =================

        BarRenderer renderer =
                (BarRenderer) plot.getRenderer();

        renderer.setBarPainter(
                new StandardBarPainter()
        );

        renderer.setShadowVisible(false);

        renderer.setMaximumBarWidth(0.08);

        renderer.setDrawBarOutline(false);

        // PREMIUM BAR COLOR

        renderer.setSeriesPaint(
                0,
                new Color(59,130,246)
        );

        // ================= AXIS FONT =================

        plot.getDomainAxis().setLabelFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        plot.getDomainAxis().setTickLabelFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        plot.getRangeAxis().setLabelFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        plot.getRangeAxis().setTickLabelFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        // ================= AXIS COLORS =================

        plot.getDomainAxis().setAxisLinePaint(
                new Color(180,180,180)
        );

        plot.getRangeAxis().setAxisLinePaint(
                new Color(180,180,180)
        );

        plot.getDomainAxis().setTickLabelPaint(
                new Color(71,85,105)
        );

        plot.getRangeAxis().setTickLabelPaint(
                new Color(71,85,105)
        );

        // ================= CHART PANEL =================

        ChartPanel chartPanel = new ChartPanel(chart);

        chartPanel.setBackground(Color.WHITE);

        JPanel chartCard = new JPanel(new BorderLayout());

        chartCard.setBackground(Color.WHITE);

        chartCard.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                        new Color(220,220,220)
                ),

                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        ));

        chartCard.add(chartPanel, BorderLayout.CENTER);

        // ================= KPI CARDS =================

        JPanel stats = new JPanel(
                new GridLayout(1,3,20,20)
        );

        stats.setBackground(new Color(241,245,249));

        stats.setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20
        ));

        float total = Math.round(
                f.getTotal() * 100
        ) / 100f;

        stats.add(createCard(
                "Total Emission",
                total + " kg",
                new Color(34,197,94)
        ));

        stats.add(createCard(
                "Highest Source",
                getHighest(f),
                new Color(59,130,246)
        ));

        stats.add(createCard(
                "Environmental Status",
                total < 80
                        ? "GOOD"
                        : total < 150
                        ? "MODERATE"
                        : "HIGH",
                new Color(239,68,68)
        ));

        // ================= CENTER PANEL =================

        JPanel center = new JPanel(new BorderLayout());

        center.setBackground(new Color(241,245,249));

        center.setBorder(BorderFactory.createEmptyBorder(
                10,25,25,25
        ));

        center.add(stats, BorderLayout.NORTH);

        center.add(chartCard, BorderLayout.CENTER);

        // ================= FOOTER =================

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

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

        center.add(footer, BorderLayout.SOUTH);

        // ================= ROOT =================

        root.add(header, BorderLayout.NORTH);

        root.add(center, BorderLayout.CENTER);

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
                26
        ));

        valueLabel.setForeground(color);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        titleLabel.setForeground(Color.GRAY);

        card.add(valueLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(titleLabel);

        return card;
    }

    // ================= HIGHEST SOURCE =================

    private String getHighest(Footprint f){

        float max = f.getTC();

        String source = "Transport";

        if(f.getEC() > max){
            max = f.getEC();
            source = "Electricity";
        }

        if(f.getFC() > max){
            max = f.getFC();
            source = "Food";
        }

        if(f.getGasC() > max){
            max = f.getGasC();
            source = "Gas";
        }

        if(f.getWasteC() > max){
            source = "Waste";
        }

        return source;
    }
}