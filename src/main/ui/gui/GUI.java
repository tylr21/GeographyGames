package ui.gui;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

import model.EventLog;
import model.Event;
import model.MainApp;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// Represents the GUI
public class GUI {

    JFrame frame;
    JPanel panel;
    MainApp app;
    JButton returnButton;
    ArrayList<String> continents;
    public static final Color BGCOLOR = new Color(139, 210, 236);


    // EFFECTS: Sets up the frame then runs the Main Menu
    public GUI() {
        app = new MainApp();
        frame = new JFrame();

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
                printLog();
                System.exit(0);
            }
        });



        frame.setTitle("Geography Games");
        frame.setSize(700, 700);
        frame.setResizable(false);

        ImageIcon image = new ImageIcon("data\\GUIImage.jpg");
        frame.setIconImage(image.getImage());
        frame.setVisible(true);

        new MainMenu(frame, app);
    }


    // EFFECTS: Returns a JPanel with a return button on the left
    public static JPanel getReturnPanel(JFrame frame, MainApp app) {
        JButton returnButton = new JButton("Return");
        returnButton.addActionListener(e -> new MainMenu(frame, app));
        returnButton.setFocusable(false);
        JPanel returnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        returnPanel.add(returnButton);
        returnPanel.setBackground(GUI.BGCOLOR);

        return returnPanel;
    }

    // REQUIRES: frame != null
    // MODIFIES: JFrame of whatever class calls it
    // EFFECTS: Updates frame to show changes
    public static void resetFrame(JFrame frame) {
        frame.revalidate();
        frame.repaint();
    }

    // MODIFIES: JButton of whatever class calls it
    // EFFECTS: Makes sets focusable to false for each button in buttons
    public static void setUnfocusable(JButton[] buttons) {
        for (JButton b : buttons) {
            b.setFocusable(false);
        }
    }


    // REQUIRES: score <= maxScore
    // EFFECTS: Returns a reaction image based on how good the score is (compared to the maximum score)
    public static ImageIcon getReactionImage(int score, int maxScore) {
        String imagePath;

        if (score == maxScore) { // Best score
            imagePath = "data\\perfectScoreSeal.png";
        } else if (score >= maxScore * 2 / 3) { // Good score
            imagePath = "data\\goodSeal.jpg";
        } else if (score >= maxScore * 1 / 3) { // Medium score
            imagePath = "data\\mediocreSeal.jpg";
        } else { // Bad score
            imagePath = "data\\badScoreSeal.jpg";
        }

        ImageIcon originalIcon = new ImageIcon(imagePath);
        Image scaledImage = originalIcon.getImage().getScaledInstance(500, 200, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    // EFFECTS: Prints logged events to terminal
    public void printLog() {
        System.out.println("------END LOG------\n");
        for (Event e : EventLog.getInstance()) {
            System.out.println(e.toString());
            System.out.println();
        }
    }
}
