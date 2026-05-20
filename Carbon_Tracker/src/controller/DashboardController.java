//package controller;
//
//import view.*;
//import model.*;
//
//import java.awt.event.*;
//import javax.swing.*;
//
//public class DashboardController implements ActionListener {
//
//    DashboardView v;
//    FootprintDAO dao = new FootprintDAO();
//
//    public DashboardController(DashboardView v){
//        this.v = v;
//
//        v.calc.addActionListener(this);
//        v.history.addActionListener(this);
//        v.chart.addActionListener(this);
//        v.analytics.addActionListener(this);
//        v.logout.addActionListener(this);
//    }
//
//    public void actionPerformed(ActionEvent e){
//
//        //  CALCULATE + SAVE + SUGGESTION
//        if(e.getSource() == v.calc){
//
//            try{
//                float t = Float.parseFloat(v.t.getText());
//                float el = Float.parseFloat(v.e.getText());
//                float f = Float.parseFloat(v.f.getText());
//                float g = Float.parseFloat(v.gas.getText());
//                float w = Float.parseFloat(v.waste.getText());
//
//                Footprint fp = new Footprint(t, el, f, g, w);
//
//                dao.save(Session.getUser(), fp);
//
//                new SuggestionView(fp);
//
//            }catch(Exception ex){
//                JOptionPane.showMessageDialog(v, "Enter valid numeric values!");
//            }
//        }
//
//        //  HISTORY
//        if(e.getSource() == v.history){
//            new HistoryView(dao.getAll(Session.getUser()));
//        }
//
//        // CHART
//        if(e.getSource() == v.chart){
//
//            try{
//                float t = Float.parseFloat(v.t.getText());
//                float el = Float.parseFloat(v.e.getText());
//                float f = Float.parseFloat(v.f.getText());
//                float g = Float.parseFloat(v.gas.getText());
//                float w = Float.parseFloat(v.waste.getText());
//
//                Footprint fp = new Footprint(t, el, f, g, w);
//
//                new ChartView(fp);
//
//            }catch(Exception ex){
//                JOptionPane.showMessageDialog(v, "Enter values to generate chart!");
//            }
//        }
//
//        //  ANALYTICS
//        if(e.getSource() == v.analytics){
//            new AnalyticsView(dao.getAll(Session.getUser()));
//        }
//
//        //  LOGOUT
//        if(e.getSource() == v.logout){
//            Session.clear();
//            v.dispose();
//            new LoginController(new LoginView());
//        }
//    }
//}
package controller;

import view.*;
import model.*;

import java.awt.event.*;
import javax.swing.*;

public class DashboardController implements ActionListener {

    DashboardView v;
    FootprintDAO dao = new FootprintDAO();

    public DashboardController(DashboardView v){

        this.v = v;

        v.calculate.addActionListener(this);
        v.history.addActionListener(this);
        v.chart.addActionListener(this);
        v.analytics.addActionListener(this);
        v.logout.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){

        // CALCULATE + SAVE + SUGGESTION
        if(e.getSource() == v.calculate){

            try{

                float t = Float.parseFloat(v.transport.getText());
                float el = Float.parseFloat(v.electricity.getText());
                float f = Float.parseFloat(v.food.getText());
                float g = Float.parseFloat(v.gas.getText());
                float w = Float.parseFloat(v.waste.getText());

                Footprint fp = new Footprint(t, el, f, g, w);

                dao.save(Session.getUser(), fp);

                new SuggestionView(fp);

            }catch(Exception ex){

                JOptionPane.showMessageDialog(v,
                        "Enter valid numeric values!");
            }
        }

        // HISTORY
        if(e.getSource() == v.history){

            new HistoryView(
                    dao.getAll(Session.getUser())
            );
        }

        // CHART
        if(e.getSource() == v.chart){

            try{

                float t = Float.parseFloat(v.transport.getText());
                float el = Float.parseFloat(v.electricity.getText());
                float f = Float.parseFloat(v.food.getText());
                float g = Float.parseFloat(v.gas.getText());
                float w = Float.parseFloat(v.waste.getText());

                Footprint fp = new Footprint(t, el, f, g, w);

                new ChartView(fp);

            }catch(Exception ex){

                JOptionPane.showMessageDialog(v,
                        "Enter values to generate chart!");
            }
        }

        // ANALYTICS
        if(e.getSource() == v.analytics){

            new AnalyticsView(
                    dao.getAll(Session.getUser())
            );
        }

        // LOGOUT
        if(e.getSource() == v.logout){

            Session.clear();

            v.dispose();

            new LoginController(
                    new LoginView()
            );
        }
    }
}