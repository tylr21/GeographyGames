package ui.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;

import model.Country;
import model.MainApp;

// Represents the higher/lower population game in the GUI
public class HLSizeGUI implements ActionListener {
    
    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for Higher/Lower population game
    public HLSizeGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {
        // Stub to make call from GameSelector work
    }




    // MODIFIES: this
    // EFFECTS: Manages behavior of inputs/guesses
    @Override
    public void actionPerformed(ActionEvent e) {
    }

    // EFFECTS: Returns string for previous country button
    public String getPreviousCountryString() {
        return null;
    }



    // ENDSCREEN METHODS

    // MODIFIES: this
    // EFFECTS: Creates GUI for the endscreen
    public void endScreen() {

    }


}
