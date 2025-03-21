package ui.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import model.Country;
import model.MainApp;

// Represents the type countries game in the GUI
public class TypeCountriesGUI implements ActionListener {


    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for the type countries game
    public TypeCountriesGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {

    }

    // MODIFIES: this
    // EFFECTS: Manages behavior of buttons and textbox
    @Override
    public void actionPerformed(ActionEvent e) {

    }




    // ENDSCREEN METHODS

    // MODIFIES: this
    // EFFECTS: Creates GUI for the type countries game endscreen
    public void endScreen() {

    }


    // MODIFIES: this
    // EFFECTS: Initializes fields for the game won endscreen
    public void setGameWonEndscreen() {
    
    }


    // MODIFIES: this
    // EFFECTS: Initializes fields for the game not won endscreen
    public void setGameNotWonEndScreen() {
    
    }

    // EFFECTS: Returns a table of the missed countries
    private JScrollPane getTable() {
        return null;
    }
}
