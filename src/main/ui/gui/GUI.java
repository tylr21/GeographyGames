package ui.gui;

import javax.swing.*;

// Represents the GUI
public class GUI {


    // EFFECTS: Sets up the frame then runs the Main Menu
    public GUI() {
        System.out.println("GUI Stub");
    }


    // EFFECTS: Returns a JPanel with a return button on the left
    public static JPanel getReturnPanel() {
        return null;
    }

    // REQUIRES: frame != null
    // MODIFIES: JFrame of whatever class calls it
    // EFFECTS: Updates frame to show changes
    public static void resetFrame(JFrame frame) {

    }

    // MODIFIES: JButton of whatever class calls it
    // EFFECTS: Makes sets focusable to false for each button in buttons
    public static void setUnfocusable(JButton[] buttons) {

    }


    // REQUIRES: score <= maxScore
    // EFFECTS: Returns a reaction image based on how good the score is (compared to the maximum score)
    public static ImageIcon getReactionImage(int score, int maxScore) {
        return null;
    }
}
