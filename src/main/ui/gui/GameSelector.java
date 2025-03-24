package ui.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.*;

import model.Country;
import model.MainApp;

// Represents the game selector menu in the GUI
public class GameSelector {
    
    private JFrame frame;
    private MainApp app; 
    private ArrayList<Country> countryList;

    private JButton population;
    private JButton size;
    private JButton type;
    private JButton guess;
    
    private JPanel mainPanel;
    private JPanel returnPanel;


    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for the game selector menu
    public GameSelector(JFrame frame, MainApp app, ArrayList<Country> countryList) {
        this.frame = frame;
        this.app = app; 
        this.countryList = countryList;

        frame.getContentPane().removeAll();
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setBackground(GUI.BGCOLOR);

        setUpMainPanel();
        setUpReturnPanel();

        panel.add(returnPanel, BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);

        frame.add(panel);
        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up mainPanel
    private void setUpMainPanel() {
        setUpButtons();
        JLabel instructions = new JLabel("Select Game", JLabel.CENTER);
        instructions.setFont(new Font("Consolas", Font.PLAIN, 30));


        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.add(instructions);
        mainPanel.add(population);
        mainPanel.add(size);
        mainPanel.add(type);
        mainPanel.add(guess);

        mainPanel.setBackground(GUI.BGCOLOR);
    }

    // MODIFIES: this
    // EFFECTS: Initializes buttons and handles behavior when pressed
    public void setUpButtons() {
        new JPanel(new GridLayout(0, 1));
        population = new JButton("Higher/Lower: Population");
        size = new JButton("Higher/Lower: Size");
        type = new JButton("Type Countries");
        guess = new JButton("Guess Countries");

        GUI.setUnfocusable(new JButton[]{population, size, type, guess});

        population.addActionListener(e -> new HLPopGUI(frame, app, countryList));
        size.addActionListener(e -> new HLSizeGUI(frame, app, countryList));
        type.addActionListener(e -> new TypeCountriesGUI(frame, app, countryList));
        guess.addActionListener(e -> new GuessingGameGUI(frame, app, countryList));
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up return panel
    //          Note: different from normal return panel because it goes back to the continent selector
    public void setUpReturnPanel() {
        returnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton returnButton = new JButton("Return to continent selector");
        returnButton.addActionListener(e -> new ContinentSelector(frame, app));
        returnPanel.add(returnButton);

        returnPanel.setBackground(GUI.BGCOLOR);
    }
}
