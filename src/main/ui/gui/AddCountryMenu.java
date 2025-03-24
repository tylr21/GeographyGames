package ui.gui;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Country;
import model.MainApp;

// Represents the add country menu in the GUI
public class AddCountryMenu implements ActionListener {

    private MainApp app;

    private JPanel infoPanel;
    private JPanel submitPanel;

    private JLabel feedback;
    private JTextField name;
    private JTextField code;
    private JComboBox<String> continentBox;
    private JTextField population;
    private JTextField size;
    private JButton submit;

    // REQUIRES: frame != null
    // EFFECTS: Creates GUI for adding countries
    public AddCountryMenu(JFrame frame, MainApp app) {
        this.app = app;

        frame.getContentPane().removeAll();

        feedback = new JLabel("Feedback: ");
        feedback.setFont(new Font("Consolas", Font.PLAIN, 20));

        setUpInfoPanel();
        JPanel mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);

        JLabel title = new JLabel("Add Country", JLabel.CENTER);
        title.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        mainPanel.add(title);
        mainPanel.add(infoPanel);


        setUpSubmitPanel();
        mainPanel.add(submitPanel);
        mainPanel.add(feedback);


        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setBackground(GUI.BGCOLOR);
        panel.add(GUI.getReturnPanel(frame, app), BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);


        frame.add(panel);
        GUI.resetFrame(frame);
    }


    // MODIFIES: this
    // EFFECTS: Initializes the submit button panel
    private void setUpSubmitPanel() {
        submit = new JButton("Submit");
        submit.setPreferredSize(new Dimension(300, 50));
        submit.addActionListener(this);
        submit.setFocusable(false);

        submitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        submitPanel.add(submit);
        submitPanel.setBackground(GUI.BGCOLOR);
    }


    // MODIFIES: this
    // EFFECTS: Initializes infoPanel and adds the labels/input boxes
    private void setUpInfoPanel() {

        infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(5, 2));
        infoPanel.setBackground(GUI.BGCOLOR);


        name = new JTextField();
        code = new JTextField();

        // Continent
        String[] continents = {"North America", "South America", "Europe", "Africa", "Asia", "Oceania"};
        continentBox = new JComboBox<String>(continents);
        continentBox.setSelectedIndex(-1);
 
        population = new JTextField();
        size = new JTextField();


        infoPanel.add(new JLabel("Country Name: "));
        infoPanel.add(name);
        infoPanel.add(new JLabel("Country Code: "));
        infoPanel.add(code);
        infoPanel.add(new JLabel("Continent: "));
        infoPanel.add(continentBox);
        infoPanel.add(new JLabel("Population: "));
        infoPanel.add(population);
        infoPanel.add(new JLabel("Size: "));
        infoPanel.add(size);
    }

    // MODIFIES: this
    // EFFECTS: Adds country if fields are correctly filled in and updates feedback label
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String countryName = name.getText();
            String countryCode = code.getText();
            String continent = continentBox.getSelectedItem().toString(); // Null pointer
            int pop = Integer.parseInt(population.getText()); // Number format exception
            int countrySize = Integer.parseInt(size.getText());

            app.addCountry(new Country(countryName, countryCode, continent, pop, countrySize));
            feedback.setText("Feedback: Country added.");
            submit.setEnabled(false);

        } catch (NullPointerException e1) {
            feedback.setText("Feedback: Please select a continent");
        } catch (NumberFormatException e2) {
            feedback.setText("Feedback: Population and Size must be numbers");
        }
    }

}
