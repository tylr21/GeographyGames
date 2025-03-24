package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import model.MainApp;

// Represents the load data menu in the GUI
public class LoadDataMenu implements ActionListener {
    
    private MainApp app;
    private JPanel mainPanel;
    private JLabel feedback;
    private JButton added;
    private JButton removed;
    private JButton all;


    // EFFECTS: Creates GUI menu for loading data 
    public LoadDataMenu(JFrame frame, MainApp app) {
        this.app = app; 
        frame.getContentPane().removeAll();
        frame.setBackground(GUI.BGCOLOR);


        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setBackground(GUI.BGCOLOR);

        setUpMainPanel();

        panel.add(mainPanel, BorderLayout.CENTER);
        panel.add(GUI.getReturnPanel(frame, app), BorderLayout.NORTH);

        frame.add(panel);

        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Sets up the main content panel of the menu
    public void setUpMainPanel() {
        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);

        added = new JButton("Load Added Countries");
        removed = new JButton("Load Removed Countries");
        all = new JButton("Load All");
        GUI.setUnfocusable(new JButton[]{added, removed, all});

        feedback = new JLabel("Feedback: ");
        feedback.setFont(new Font("Consolas", Font.PLAIN, 20));


        added.addActionListener(this);
        removed.addActionListener(this);
        all.addActionListener(this);

        JLabel instructions = new JLabel("Load Data", JLabel.CENTER);
        instructions.setFont(new Font("Consolas", Font.PLAIN, 30));

        mainPanel.add(instructions);
        mainPanel.add(added);
        mainPanel.add(removed);
        mainPanel.add(all);
        mainPanel.add(feedback);
    }



    // MODIFIES: this
    // EFFECTS: Handles button behavior when pressed (loading data based on which button)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == added) {
            feedback.setText("Feedback: Loaded added countries.");
            app.loadData("a");
        } else if (e.getSource() == removed) {
            feedback.setText("Feedback: Loaded removed countries.");
            app.loadData("r");
        } else if (e.getSource() == all) {
            feedback.setText("Feedback: Loaded added and removed countries.");
            app.loadData("b");
        }
    }
}
