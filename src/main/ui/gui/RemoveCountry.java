package ui.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import model.MainApp;

// Represents the remove country menu in the GUI
public class RemoveCountry implements ActionListener {
    
    private MainApp app;
    private JPanel panel;
    private JPanel mainPanel;

    private JLabel feedback;
    private JLabel instructions;

    private JTextField textBox;

    // REQUIRES: frame != null
    // EFFECTS: Creates GUI for the remove country menu
    public RemoveCountry(JFrame frame, MainApp app) {
        this.app = app;
        frame.getContentPane().removeAll();

        setUpPanels();
        setUpLabels();


        textBox = new JTextField(30);
        textBox.setFont(new Font("Consolas", Font.PLAIN, 30));
        textBox.addActionListener(this);

        JPanel textBoxPanel = new JPanel(new FlowLayout());
        textBoxPanel.setLayout(new FlowLayout());
        textBoxPanel.setBackground(GUI.BGCOLOR);


        JButton submit = new JButton("Submit");
        submit.setFocusable(false);
        submit.addActionListener(this);
        
        
        mainPanel.add(instructions);
        textBoxPanel.add(textBox);
        textBoxPanel.add(submit);

        mainPanel.add(textBoxPanel);
        mainPanel.add(feedback);

        panel.add(GUI.getReturnPanel(frame, app), BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);

        frame.add(panel);

        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Initializes panel and mainPanel
    public void setUpPanels() {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);
    }

    // MODIFIES: this
    // EFFECTS: Initializes labels
    public void setUpLabels() {
        feedback = new JLabel("Feedback: ");
        feedback.setFont(new Font("Consolas", Font.PLAIN, 30));

        instructions = new JLabel("Type country to remove:", JLabel.CENTER);
        instructions.setFont(new Font("Consolas", Font.PLAIN, 40));
    }

    // MODIFIES: this
    // EFFECTS: Removes country if it exists and updates feedback label
    @Override
    public void actionPerformed(ActionEvent e) {
        Boolean successful = app.removeCountry(textBox.getText().toLowerCase());

        if (successful) {
            feedback.setText("Feedback: Country removed!");
            textBox.setText("");
        } else {
            feedback.setText("Feedback: Country does not exist");
        }
    }


}
