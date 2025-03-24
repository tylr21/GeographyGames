package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

import model.Country;
import model.HigherLower;
import model.HigherLowerSize;
import model.MainApp;

// Represents the higher/lower population game in the GUI
public class HLSizeGUI implements ActionListener {
    
    // Main fields
    private JFrame frame;
    private JPanel mainPanel; 
    private JPanel returnPanel;
    private JPanel infoPanel;
    private JLabel score;
    private JButton option1;
    private JButton option2;
    private JButton endGame;
    private JButton returnToMM;

    private JButton currentCountryButton; // Either option1 or option2, is set to the button that has currentCountry (no stats)

    private MainApp app;
    private HigherLower game; 
    
    // Endscreen fields
    private JPanel panel;
    private JLabel reaction;



    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for Higher/Lower population game
    public HLSizeGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {
        this.app = app;
        this.frame = frame;
        
        game = new HigherLowerSize(countryList);

        
        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout());
        
        setUpMainPanel();
        setUpReturnPanel();

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(returnPanel, BorderLayout.NORTH);

        GUI.resetFrame(frame);
    }


    // MODIFIES: this
    // EFFECTS: Initializes and setst up returnPanel
    private void setUpReturnPanel() {
        returnPanel = new JPanel(new BorderLayout());
        endGame = new JButton("End Game");
        returnToMM = new JButton("Return to Main Menu");

        GUI.setUnfocusable(new JButton[]{endGame, returnToMM});
        endGame.addActionListener(this);
        returnToMM.addActionListener(this);


        returnPanel.add(endGame, BorderLayout.EAST);
        returnPanel.add(returnToMM, BorderLayout.WEST);
        returnPanel.setBackground(new Color(139, 210, 236));
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up mainPanel
    private void setUpMainPanel() {
        // Center panel with game info/controls
        mainPanel = new JPanel(new BorderLayout()); // Use BorderLayout for the main panel
        mainPanel.setBackground(GUI.BGCOLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
    

        setUpInfoPanel();
    
    
        // Buttons panel
        JPanel gameButtons = new JPanel(new GridLayout(1, 2)); // 1 row, 2 columns for the buttons
        gameButtons.setBackground(GUI.BGCOLOR);
        option1 = new JButton(getPreviousCountryString());
        option1.setFont(new Font("Consolas", Font.PLAIN, 20));
        option2 = new JButton(game.getCurrentCountry().getName());
        option2.setFont(new Font("Consolas", Font.PLAIN, 20));

        option1.addActionListener(this);
        option2.addActionListener(this);


        gameButtons.add(option1);
        gameButtons.add(option2);

        currentCountryButton = option2;

        GUI.setUnfocusable(new JButton[]{option1, option2});
    
        mainPanel.add(infoPanel, BorderLayout.NORTH);
        mainPanel.add(gameButtons, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up infoPanel
    private void setUpInfoPanel() {
        infoPanel = new JPanel(new GridLayout(4, 1));
        infoPanel.setBackground(GUI.BGCOLOR);
    
        // Add instructions to infoPanel
        infoPanel.add(new JLabel("Higher/Lower Size", JLabel.CENTER));
        infoPanel.add(new JLabel("Two countries are provided, click the one with the higher size (km^2).", 
                                 JLabel.CENTER));

        infoPanel.add(new JLabel("The game ends when you get one wrong.", JLabel.CENTER));
        score = new JLabel("Score: " + game.getScore() + " / " + (game.getTotalCountries() - 1), JLabel.CENTER);
        infoPanel.add(score);
    }





    // MODIFIES: this
    // EFFECTS: Manages behavior of inputs/guesses
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == endGame) {
            endScreen();
        } else if (e.getSource() == returnToMM) {
            new MainMenu(frame, app);
        } else if (e.getSource() == option1) {
            manageOption1();
        } else if (e.getSource() == option2) {
            manageOption2();
        }
    }


    // FOLLOWING 2 METHODS ARE THE SAME SPECIFICATIONS:

    // MODIFIES: this
    // EFFECTS: Manages guess when respective button is pressed, updates buttons based on guess
    private void manageOption2() {
        if (currentCountryButton.equals(option1)) {

            String feedback = game.manageGuess("l");
            if (feedback.contains("Correct")) {
                setOption2();
            } else {
                endScreen();
            }
        } else {

            String feedback = game.manageGuess("h");
            if (feedback.contains("Correct")) {
                setOption1();
            } else {
                endScreen();
            }
        }
    }

    private void manageOption1() {
        if (currentCountryButton.equals(option1)) {

            String feedback = game.manageGuess("h");
            if (feedback.contains("Correct")) {
                setOption2();
            } else {
                endScreen();
            }
        } else {

            String feedback = game.manageGuess("l");
            if (feedback.contains("Correct")) {
                setOption1();
            } else {
                endScreen();
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: Updates score/buttons with option2 as the currentCountry
    private void setOption1() {
    
        if (game.getGameWon()) {
            endScreen();
            return;
        }
        
        currentCountryButton = option1;
        option1.setText(game.getCurrentCountry().getName());
        option2.setText(getPreviousCountryString());

        score.setText("Score: " + game.getScore() + " / " + (game.getTotalCountries() - 1));
    }

    // MODIFIES: this
    // EFFECTS: Updates score/buttons with option2 as the currentCountry
    private void setOption2() {
        if (game.getGameWon()) {
            endScreen();
            return;
        }

        currentCountryButton = option2;
        option1.setText(getPreviousCountryString());
        option2.setText(game.getCurrentCountry().getName());

        score.setText("Score: " + game.getScore() + " / " + (game.getTotalCountries() - 1));
    }




    // EFFECTS: Returns string for previous country button
    public String getPreviousCountryString() {
        return game.getPreviousCountry().getName() + " - " 
            + String.format("%,d", game.getPreviousCountry().getSize());
    }



    // ENDSCREEN METHODS

    // MODIFIES: this
    // EFFECTS: Creates GUI for the endscreen
    public void endScreen() {
        frame.getContentPane().removeAll();


        JPanel info = getInfoPanel();

        reaction = new JLabel(GUI.getReactionImage(game.getScore(), game.getTotalCountries() - 1), JLabel.CENTER);

        JButton cont = new JButton("Continue");
        cont.addActionListener(e -> new MainMenu(frame, app));
        cont.setFocusable(false);

        panel = new JPanel(new GridLayout(0, 1, 0, 5));
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        panel.add(info);
        panel.add(reaction);
        panel.add(cont);
        frame.add(panel);

        GUI.resetFrame(frame);
    }

    // EFFECTS: Returns JPanel of info for the endScreen
    private JPanel getInfoPanel() {
        JPanel info = new JPanel(new GridLayout(0, 1));
        info.setBackground(GUI.BGCOLOR);

        JLabel gameOver = new JLabel("Game Over", JLabel.CENTER);
        gameOver.setFont(new Font("Consolas", Font.PLAIN, 30));

        JLabel status;
        if (game.getGameWon()) {
            status = new JLabel("You win!", JLabel.CENTER);
        } else {
            status = new JLabel("You lost :(", JLabel.CENTER);
        }
        status.setFont(new Font("Consolas", Font.PLAIN, 25));


        JLabel score = new JLabel("Final Score: " + game.getScore() + " / " + (game.getTotalCountries() - 1), 
                                  JLabel.CENTER);
        score.setFont(new Font("Consolas", Font.PLAIN, 20));

        info.add(gameOver);
        info.add(status);
        info.add(score);
        return info;
    }


}
