package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

import model.Country;
import model.MainApp;
import model.TypeCountries;

// Represents the type countries game in the GUI
public class TypeCountriesGUI implements ActionListener {

    private JFrame frame;
    private MainApp app; 
    private TypeCountries game;

    private JPanel mainPanel;
    private JPanel returnPanel;

    private JButton endGame;
    private JButton returnToMM;
    private JButton submitButton;

    private JLabel score;
    private JLabel feedbackBox;

    private JTextField textBox;

    private JPanel panel;


    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for the type countries game
    public TypeCountriesGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {
        this.frame = frame;
        this.app = app;
        this.game = new TypeCountries(countryList);

        frame.getContentPane().removeAll();


        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));


        setUpReturnPanel();
        setUpMainPanel();

        panel.add(returnPanel, BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);

        frame.add(panel);
        GUI.resetFrame(frame);
    }


    // MODIFIES: this
    // EFFECTS: Initializes and sets up the mainPanel
    private void setUpMainPanel() {
        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);

        JLabel header = new JLabel("Type Countries", JLabel.CENTER);
        header.setFont(new Font("Consolas", Font.PLAIN, 30));

        score = new JLabel("Score: 0 / " + game.getTotalCountries(), JLabel.CENTER);
        score.setFont(new Font("Consolas", Font.PLAIN, 20));


        JPanel textBoxPanel = new JPanel(new FlowLayout());
        textBoxPanel.setLayout(new FlowLayout());
        textBoxPanel.setBackground(GUI.BGCOLOR);

        textBox = new JTextField(30);
        textBox.setFont(new Font("Consolas", Font.PLAIN, 30));
        textBox.addActionListener(this);

        submitButton = new JButton("Submit");
        submitButton.setFocusable(false);
        submitButton.addActionListener(this);

        textBoxPanel.add(textBox);
        textBoxPanel.add(submitButton);


        feedbackBox = new JLabel("Feedback: ");
        feedbackBox.setFont(new Font("Consolas", Font.PLAIN, 16));

        mainPanel.add(header);
        mainPanel.add(score);
        mainPanel.add(textBoxPanel);
        mainPanel.add(feedbackBox);
    }


    // MODIFIES: this
    // EFFECTS: Initializes and sets up the returnPanel
    private void setUpReturnPanel() {
        returnPanel = new JPanel(new BorderLayout());
        endGame = new JButton("End Game");
        returnToMM = new JButton("Return to Main Menu");

        GUI.setUnfocusable(new JButton[]{endGame, returnToMM});
        endGame.addActionListener(this);
        returnToMM.addActionListener(this);

        returnPanel.add(endGame, BorderLayout.EAST);
        returnPanel.add(returnToMM, BorderLayout.WEST);
        returnPanel.setBackground(GUI.BGCOLOR);
    }




    // MODIFIES: this
    // EFFECTS: Manages behavior of buttons and textbox
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == endGame) {
            endScreen();
        } else if (e.getSource() == returnToMM) {
            new MainMenu(frame, app);
        } else if (e.getSource() == textBox || e.getSource() == submitButton) {

            String input = textBox.getText();

            String feedback = game.manageGuess(input);

            if (feedback.contains("Not")) { // Incorrect guess
                feedbackBox.setText("Feedback: \"" + input + "\" is not a country (or has already been typed).");
            } else { // Correct guess

                if (game.gameOver()) {
                    endScreen();
                    return;
                }

                feedbackBox.setText("Feedback: Correct!");
                score.setText("Score: " + game.getScore() + " / " + game.getTotalCountries());
                textBox.setText("");

            }
        }
    }



    // ----- ENDSCREEN METHODS ----- 

    // MODIFIES: this
    // EFFECTS: Creates GUI for the type countries game endscreen
    public void endScreen() {
        frame.getContentPane().removeAll();

        panel = new JPanel(new GridLayout(0, 1, 0, 5));
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        
        if (game.getScore() == game.getTotalCountries()) { // Game won
            setGameWonEndscreen();
        } else {
            setGameNotWonEndScreen();
        }

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> new MainMenu(frame, app));
        panel.add(continueButton);

        frame.add(panel);

        GUI.resetFrame(frame);
    }


    // MODIFIES: this
    // EFFECTS: Initializes fields for the game won endscreen
    public void setGameWonEndscreen() {
        JLabel title = new JLabel("You win!", JLabel.CENTER);
        title.setFont(new Font("Consolas", Font.PLAIN, 30));

        JLabel finalScore = new JLabel("Final score: " + game.getScore() + " / " + game.getTotalCountries(),
                                        JLabel.CENTER);
        finalScore.setFont(new Font("Consolas", Font.PLAIN, 25));

        JLabel reaction = new JLabel(GUI.getReactionImage(game.getScore(), game.getTotalCountries()), JLabel.CENTER);

        JPanel info = new JPanel(new GridLayout(0, 1));
        info.setBackground(GUI.BGCOLOR);

        info.add(title);
        info.add(finalScore);

        panel.add(info);
        panel.add(reaction);
    }


    // MODIFIES: this
    // EFFECTS: Initializes fields for the game not won endscreen
    public void setGameNotWonEndScreen() {
        JPanel info = getInfoPanel();
        JScrollPane scrollPane = getTable();
        JLabel reaction = new JLabel(GUI.getReactionImage(game.getScore(), game.getTotalCountries()), JLabel.CENTER);

        panel.add(info);
        panel.add(scrollPane);
        panel.add(reaction);
    }


    // MODIFIES: this
    // EFFECTS: Initializes and sets up the infoPanel
    private JPanel getInfoPanel() {

        JLabel gameOver = new JLabel("Game Over", JLabel.CENTER);
        gameOver.setFont(new Font("Consolas", Font.PLAIN, 30)); 

        JLabel finalScore = new JLabel("Final score: " + game.getScore() + " / " + game.getTotalCountries(), 
                                        JLabel.CENTER);
        finalScore.setFont(new Font("Consolas", Font.PLAIN, 25));

        JLabel missed = new JLabel("Countries you missed: ");

        JPanel info = new JPanel(new GridLayout(0, 1));
        info.setBackground(GUI.BGCOLOR);

        info.add(gameOver);
        info.add(finalScore);
        info.add(missed);
        return info;
    }


    // EFFECTS: Returns a table of the missed countries
    private JScrollPane getTable() {
        ArrayList<String> missedCountries = game.getMissedCountries();

        String[] columns = {"ID", "Name"};
        Object[][] data = new Object[missedCountries.size()][2];
    
        for (int i = 0; i < missedCountries.size(); i++) {
            data[i][0] = i + 1;
            data[i][1] = missedCountries.get(i);
        }

        JTable table = new JTable(data, columns);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        return scrollPane;
    }
}
