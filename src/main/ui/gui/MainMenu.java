package ui.gui;

import java.awt.*;
import javax.swing.*;
import model.MainApp;

// Represents the main menu in the GUI
public class MainMenu {
    
    private JFrame frame;
    private JPanel panel;

    private JButton gameButton;
    private JButton addCountry;
    private JButton removeCountry;
    private JButton viewCountries;
    private JButton saveData;
    private JButton loadData;
    private JButton exit;

    MainApp app;

    // REQUIRES: frame != null
    // EFFECTS: Creates MainMenu GUI
    public MainMenu(JFrame frame, MainApp app) {
        this.frame = frame;
        this.app = app;


        frame.getContentPane().removeAll();

        setUpButtons();

        // Create panel
        panel = new JPanel(new GridLayout(0, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setBackground(GUI.BGCOLOR);
        frame.add(panel, BorderLayout.CENTER);
        
        JLabel mainLabel = new JLabel("Main Menu", JLabel.CENTER);
        mainLabel.setFont(new Font("Consolas", Font.PLAIN, 25));

        // Add buttons to panel
        panel.add(mainLabel);
        panel.add(gameButton);
        panel.add(addCountry);
        panel.add(removeCountry);
        panel.add(viewCountries);
        panel.add(saveData);
        panel.add(loadData);
        panel.add(exit);

        GUI.resetFrame(frame);
    }

    
    // MODIFIES: this
    // EFFECTS: Initializes buttons and handles behavior of when they are pressed 
    public void setUpButtons() {
        gameButton = new JButton("Select Game");
        addCountry = new JButton("Add Country");
        removeCountry = new JButton("Remove Country");
        viewCountries = new JButton("View Countries");
        saveData = new JButton("Save Data");
        loadData = new JButton("Load Data");
        exit = new JButton("Exit");

        GUI.setUnfocusable(new JButton[]{gameButton, addCountry, removeCountry, 
                                         viewCountries, saveData, loadData, exit});

        gameButton.addActionListener(e -> new ContinentSelector(frame, app)); // Goes to continents, then games
        addCountry.addActionListener(e -> new AddCountryMenu(frame, app));
        removeCountry.addActionListener(e -> new RemoveCountry(frame, app));
        viewCountries.addActionListener(e -> new ViewCountryMenu(frame, app));
        saveData.addActionListener(e -> new SaveDataMenu(frame, app));
        loadData.addActionListener(e -> new LoadDataMenu(frame, app));
        exit.addActionListener(e -> exitGame());
    }


    // EFFECTS: Prints log and exits program
    public void exitGame() {
        GUI.printLog();
        System.exit(0);
    }
}