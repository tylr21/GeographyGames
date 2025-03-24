package ui.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.*;

import model.MainApp;

// Represents the continent selection menu in the GUI
public class ContinentSelector implements ActionListener {

    private JFrame frame;

    private JCheckBox all;
    private JCheckBox na;
    private JCheckBox sa;
    private JCheckBox eu;
    private JCheckBox af;
    private JCheckBox as;
    private JCheckBox oc;

    JButton next;
    Font font;

    ArrayList<String> continentList;
    JPanel mainPanel;


    MainApp app;

    // REQUIRES: frame != null
    // EFFECTS: Creates GUI for continent selector menu
    public ContinentSelector(JFrame frame, MainApp app) {
        this.frame = frame;
        this.app = app; 


        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout());
        font = new Font("Consolas", Font.PLAIN, 20); // Special font to make it larger

        JPanel panel = new JPanel(new BorderLayout());

        setUpMainPanel();

        panel.add(GUI.getReturnPanel(frame, app), BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);
        frame.add(panel);

        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up mainPanel
    private void setUpMainPanel() {
        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        mainPanel.setBackground(GUI.BGCOLOR);


        setUpCheckBoxes();
        setUpNextButton();


        mainPanel.add(new JLabel("Select which continents you want:", JLabel.CENTER));
        mainPanel.add(all);
        mainPanel.add(na);
        mainPanel.add(sa);
        mainPanel.add(eu);
        mainPanel.add(af);
        mainPanel.add(as);
        mainPanel.add(oc);
        mainPanel.add(next);
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up checkboxes
    public void setUpCheckBoxes() {

        all = new JCheckBox("All");
        na = new JCheckBox("North America");
        sa = new JCheckBox("South America");
        eu = new JCheckBox("Europe");
        af = new JCheckBox("Africa");
        as = new JCheckBox("Asia");
        oc = new JCheckBox("Oceania");

        ArrayList<JCheckBox> checkBoxes = new ArrayList<>();
        Collections.addAll(checkBoxes, all, na, sa, eu, af, as, oc);
        for (JCheckBox c : checkBoxes) {
            c.setFont(font);
            c.setBackground(GUI.BGCOLOR); 
            c.setFocusable(false); 
        }
    }


        // MODIFIES: this
    // EFFECTS: Initializes and sets up next button
    public void setUpNextButton() {
        next = new JButton("Continue");
        next.setFocusable(false);
        next.addActionListener(this);
    }


    // MODIFIES: this
    // EFFECTS: For each checkbox that is checked, adds the respective continent name to continentList 
    @Override
    public void actionPerformed(ActionEvent e) {
        continentList = new ArrayList<>();

        addContinentNames();

        if (continentList.size() != 0) {
            new GameSelector(frame, app, app.makeGameCountryList(continentList));
        } 
    }

    // MODIFIES: this
    // EFFECTS: For each checkbox that is checked, adds the respective continent name to continentList (Helper)
    private void addContinentNames() {
        if (all.isSelected()) {
            continentList.add("All");
        }
        if (na.isSelected()) {
            continentList.add("North America");
        } 
        if (sa.isSelected()) {
            continentList.add("South America");
        }
        if (eu.isSelected()) {
            continentList.add("Europe");
        }
        if (af.isSelected()) {
            continentList.add("Africa");
        }
        if (as.isSelected()) {
            continentList.add("Asia");
        }
        if (oc.isSelected()) {
            continentList.add("Oceania");
        }
    }



}
