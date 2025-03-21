package ui.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;

import model.Country;
import model.MainApp;

// Represents the guessing game in the GUI
public class GuessingGameGUI implements ActionListener {
    

    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for the type countries game
    public GuessingGameGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {

    }


    // EFFECTS: Manages user input behavior
    @Override
    public void actionPerformed(ActionEvent e) {

    }


    // ENDSCREEN METHODS


    // MODIFIES: this
    // EFFECTS: Creates GUI for the guessing game endscreen
    public void endScreen() {

    }


}
