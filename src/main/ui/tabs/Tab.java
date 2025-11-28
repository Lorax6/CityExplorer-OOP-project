package ui.tabs;

import javax.swing.JButton;
import javax.swing.JPanel;

import model.EventLog;
import model.Event;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ui.VanExUI;

public class Tab extends JPanel {
    
    private final VanExUI controller;

    //REQUIRES: VanExUI controller that hold this tab
    public Tab(VanExUI controller) {
        this.controller = controller;
    }

    //EFFECTS: creates and returns row with button included
    public JPanel formatButtonRow(JButton b) {
        JPanel p = new JPanel();
        p.setLayout(new FlowLayout());
        p.add(b);

        return p;
    }

    //EFFECTS: returns the VanExUI controller for this tab
    public VanExUI getController() {
        return controller;
    }

    public JButton quitButton() {
        JButton quit = new JButton("Quit");
        quit.addActionListener(new QuitListener());
        quit.setAlignmentX(Component.CENTER_ALIGNMENT);
        return quit;
    }

    private class QuitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            printLog(EventLog.getInstance());
            System.exit(0);
        }
    
    }

    private void printLog(EventLog el) {
        for (Event next : el) {
            System.out.println(next.toString() + "\n");
        }
    }


}
