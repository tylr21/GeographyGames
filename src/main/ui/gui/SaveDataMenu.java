package ui.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;

import model.MainApp;

// Represents the save data menu in the GUI
public class SaveDataMenu implements ActionListener {
    
    private MainApp app;
    private JPanel mainPanel;
    private JButton added;
    private JButton removed;
    private JButton all;
    private JLabel feedback;


    // REQUIRES: frame != null
    // MODIFIES: addedCountries.json, removedCountries.json
    // EFFECTS: Creates menu GUI for saving data
    public SaveDataMenu(JFrame frame, MainApp app) {
        this.app = app; 

        frame.getContentPane().removeAll();
        
        setUpMainPanel();

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        panel.add(GUI.getReturnPanel(frame, app), BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);

        frame.add(panel);

        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Sets up the main content panel
    private void setUpMainPanel() {
        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);

        added = new JButton("Save Added Countries");
        removed = new JButton("Save Removed Countries");
        all = new JButton("Save All");
        GUI.setUnfocusable(new JButton[]{added, removed, all});

        added.addActionListener(this);
        removed.addActionListener(this);
        all.addActionListener(this);

        JLabel instructions = new JLabel("Save Data", JLabel.CENTER);
        instructions.setFont(new Font("Consolas", Font.PLAIN, 40));

        feedback = new JLabel("Feedback: ");
        feedback.setFont(new Font("Consolas", Font.PLAIN, 20));

        mainPanel.add(instructions);
        mainPanel.add(added);
        mainPanel.add(removed);
        mainPanel.add(all);
        mainPanel.add(feedback);
    }

    // MODIFIES: addedCountries.json, removedCountries.json
    // EFFECTS: Saves data to a file depending on what button was pressed
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == added) {
            try {
                app.saveData("a");
            } catch (IOException e1) {
                e1.printStackTrace();
            }

            feedback.setText("Feedback: Saved added countries.");

        } else if (e.getSource() == removed) {
            try {
                app.saveData("r");
            } catch (IOException e1) {
                e1.printStackTrace();
            }

            feedback.setText("Feedback: Saved removed countries.");

        } else if (e.getSource() == all) {
            try {
                app.saveData("b");
            } catch (IOException e1) {
                e1.printStackTrace();
            }

            feedback.setText("Feedback: Saved added and removed countries.");
        }
    }
}
