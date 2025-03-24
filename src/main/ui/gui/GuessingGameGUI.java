package ui.gui;

import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;

import model.Country;
import model.GuessCountry;
import model.MainApp;

// Represents the guessing game in the GUI
public class GuessingGameGUI implements ActionListener {
    
    private JFrame frame;
    private MainApp app;
    private GuessCountry game;

    private JPanel mainPanel;

    private JPanel returnPanel;
    private JButton endGame;
    private JButton returnToMM;

    private JButton skipButton;
    private JButton submitButton;

    private JLabel continent;
    private JLabel population;
    private JLabel size;

    private JLabel feedbackLabel; 

    private JTextField textBox;
    private JLabel score;
    private JLabel skips;
    private JLabel mistakes;


    // REQUIRES: frame != null, countryList.size() > 0
    // EFFECTS: Creates GUI for the type countries game
    public GuessingGameGUI(JFrame frame, MainApp app, ArrayList<Country> countryList) {
        this.frame = frame;
        this.app = app; 
        this.game = new GuessCountry(countryList);

        frame.getContentPane().removeAll();

        setUpReturnPanel();
        setUpMainPanel(); 

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        panel.add(returnPanel, BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);

        frame.add(panel);
        GUI.resetFrame(frame);
    }

    // MODIFIES: this
    // EFFECTS: Initializes and sets up return panel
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


    // MODIFES: this
    // EFFECTS: Sets up and initializes main panel
    public void setUpMainPanel() {
        mainPanel = new JPanel(new GridLayout(0, 1));
        mainPanel.setBackground(GUI.BGCOLOR);

        JPanel introPanel = getIntroPanel();

        JPanel scorePanel = getScorePanel();

        JPanel countryStatsPanel = getCountryStatsPanel();
        JPanel textBoxPanel = getControlsPanel();

        feedbackLabel = new JLabel("Feedback: ");
        feedbackLabel.setFont(new Font("Consolas", Font.PLAIN, 16)); 

        mainPanel.add(introPanel);
        mainPanel.add(scorePanel);
        mainPanel.add(countryStatsPanel);
        mainPanel.add(textBoxPanel);
        mainPanel.add(feedbackLabel);
    }

    // EFFECTS: Returns JPanel of current country stats
    private JPanel getCountryStatsPanel() {
        JPanel countryStatsPanel = new JPanel(new GridLayout(0, 1));
        countryStatsPanel.setBackground(GUI.BGCOLOR);

        continent = new JLabel("Continent: " + game.getCurrentCountry().getContinent(), JLabel.CENTER);
        continent.setFont(new Font("Consolas", Font.PLAIN, 20));

        population = new JLabel("Population: " + String.format("%,d", game.getCurrentCountry().getPopulation()),
                                 JLabel.CENTER);
        population.setFont(new Font("Consolas", Font.PLAIN, 20));

        size = new JLabel("Size: " + String.format("%,d", game.getCurrentCountry().getSize()), JLabel.CENTER);
        size.setFont(new Font("Consolas", Font.PLAIN, 20));
        
        
        countryStatsPanel.add(continent);
        countryStatsPanel.add(population);
        countryStatsPanel.add(size);

        return countryStatsPanel;
    }


    // EFFECTS: Returns JPanel of score stats
    private JPanel getScorePanel() {
        JPanel scorePanel = new JPanel(new GridLayout(0, 1));
        scorePanel.setBackground(GUI.BGCOLOR);
        
        score = new JLabel("Score: 0 / " + game.getTotalCountries(), JLabel.CENTER);
        score.setFont(new Font("Consolas", Font.PLAIN, 20));

        skips = new JLabel("Skips: 0", JLabel.CENTER);
        skips.setFont(new Font("Consolas", Font.PLAIN, 20));

        mistakes = new JLabel("Mistakes: 0", JLabel.CENTER);
        mistakes.setFont(new Font("Consolas", Font.PLAIN, 20));


        scorePanel.add(score);
        scorePanel.add(skips);
        scorePanel.add(mistakes);
        scorePanel.add(new JSeparator());
        return scorePanel;
    }

    // EFFECTS: Returns JPanel of introduction labels
    private JPanel getIntroPanel() {
        JPanel introPanel = new JPanel(new GridLayout(0, 1));
        introPanel.setBackground(GUI.BGCOLOR);

        JLabel title = new JLabel("Guess the Country", JLabel.CENTER);
        title.setFont(new Font("Times New Roman", Font.PLAIN, 25));
        JLabel instructions1 = new JLabel("A country's continent, population, and size are provided. "
                                        + "Type what country it is.", JLabel.CENTER);
        JLabel instructions2 = new JLabel("The game ends when you press end game or there are no more countries.",
                                           JLabel.CENTER);
        JLabel instructions3 = new JLabel("Press \"Skip\" or type \"s\" to skip the current country.", JLabel.CENTER);

        introPanel.add(title);
        introPanel.add(instructions1);
        introPanel.add(instructions2);
        introPanel.add(instructions3);
        introPanel.add(new JSeparator());
        return introPanel;
    }


    // EFFECTS: Returns JPanel of game controls
    private JPanel getControlsPanel() {
        JPanel fullPanel = new JPanel(new GridLayout(2, 1));

        JPanel textBoxPanel = new JPanel(new FlowLayout());
        textBoxPanel.setBackground(GUI.BGCOLOR);
        textBox = new JTextField(30);
        textBox.setFont(new Font("Consolas", Font.PLAIN, 30));
        textBox.addActionListener(this);
        textBoxPanel.add(textBox);

        fullPanel.add(textBoxPanel);
        fullPanel.add(getButtonsPanel());
        return fullPanel;
    }


    // EFFECTS: Returns JPanel of game buttons
    private JPanel getButtonsPanel() {
        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.setBackground(GUI.BGCOLOR);

        skipButton = new JButton("Skip");
        skipButton.addActionListener(this);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        GUI.setUnfocusable(new JButton[]{skipButton, submitButton});

        buttonsPanel.add(skipButton);
        buttonsPanel.add(submitButton);
        return buttonsPanel;
    }



    // EFFECTS: Manages user input behavior
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == endGame) {
            endScreen();
        } else if (e.getSource() == returnToMM) {
            new MainMenu(frame, app);
        } else if (e.getSource() == submitButton) {
            manageGuess(textBox.getText());
        } else if (e.getSource() == skipButton) {
            manageGuess("s");
        } else if (e.getSource() == textBox) {
            manageGuess(textBox.getText());
        }
    }

    // MODIFIES: this
    // EFFECTS: Updates labels and game depending on if guess is correct
    public void manageGuess(String guess) {

        String feedback = game.manageGuess(guess);

        if (game.gameOver()) {
            endScreen();
            return;
        }


        if (feedback.contains("Incorrect")) {      // Incorrect
            feedbackLabel.setText("Feedback: " + feedback);
        } else if (feedback.contains("Correct")) { // Correct
            updateStats();
            feedbackLabel.setText("Feedback: Correct!");
        } else {                                     // Skipped
            updateStats();
            feedbackLabel.setText("Feedback: Country Skipped. " + feedback);
        }

        updateScore();
        textBox.setText("");
    }

    // MODIFIES: this
    // EFFECTS: Updates score labels
    public void updateScore() {
        score.setText("Score: " + game.getScore() + " / " + game.getTotalCountries());
        skips.setText("Skips: " + game.getSkips());
        mistakes.setText("Mistakes: " + game.getMistakes());
    }

    // MODIFIES: this
    // EFFECTS: Updates stats labels
    public void updateStats() {
        continent.setText("Continent: " + game.getCurrentCountry().getContinent());
        population.setText("Population: " + String.format("%,d", game.getCurrentCountry().getPopulation()));
        size.setText("Size: " + String.format("%,d", game.getCurrentCountry().getSize()));
    }




    // ENDSCREEN METHODS


    // MODIFIES: this
    // EFFECTS: Creates GUI for the guessing game endscreen
    public void endScreen() {
        frame.getContentPane().removeAll();

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 5));
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        JPanel titlePanel = getTitlePanel();


        JPanel statsPanel = getEndScreenStats();
        JLabel reaction = new JLabel(GUI.getReactionImage(game.getScore(), game.getTotalCountries()), JLabel.CENTER);

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> new MainMenu(frame, app));
        continueButton.setFocusable(false);

        panel.add(titlePanel);
        panel.add(statsPanel);
        panel.add(reaction);
        panel.add(continueButton);

        frame.add(panel);
        GUI.resetFrame(frame);
    }

    // EFFECTS: Returns title panel of endscreen
    private JPanel getTitlePanel() {
        JPanel titlePanel = new JPanel(new GridLayout(0, 1));
        titlePanel.setBackground(GUI.BGCOLOR);
        JLabel gameOver = new JLabel("Game Over", JLabel.CENTER);
        gameOver.setFont(new Font("Times New Roman", Font.PLAIN, 35));

        titlePanel.add(gameOver);
        JLabel status = new JLabel("You lost :(", JLabel.CENTER);
        status.setFont(new Font("Times New Roman", Font.PLAIN, 25));
        if (game.getScore() == game.getTotalCountries() && game.getMistakes() == 0) {
            status.setText("Perfect score!!!");
        } else if (game.getScore() == game.getTotalCountries()) {
            status.setText("You win!");
        }

        titlePanel.add(status);
        titlePanel.add(new JSeparator());
        return titlePanel;
    }


    // EFFECTS: Returns stats panel for the endScreen
    private JPanel getEndScreenStats() {
        JPanel statsPanel = new JPanel(new GridLayout(0, 1));
        statsPanel.setBackground(GUI.BGCOLOR);

        JLabel finalScore = new JLabel("Final Score: " + game.getScore() + " / " + game.getTotalCountries(), 
                                        JLabel.CENTER);
        finalScore.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        JLabel skips = new JLabel("Skips: " + game.getSkips(), JLabel.CENTER);
        skips.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        JLabel mistakes = new JLabel("Mistakes: " + game.getMistakes(), JLabel.CENTER);
        mistakes.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        statsPanel.add(finalScore);
        statsPanel.add(skips);
        statsPanel.add(mistakes);
        return statsPanel;
    }


}
