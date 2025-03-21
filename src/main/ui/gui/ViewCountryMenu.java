package ui.gui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import model.Country;
import model.MainApp;

// Represents the view country menu in the GUI
public class ViewCountryMenu {
 
    JFrame frame;
    MainApp app;

    JScrollPane scrollPane;

    // REQUIRES: frame != null
    // EFFECTS: Creates GUI for viewing country menu
    public ViewCountryMenu(JFrame frame, MainApp app) {

        this.app = app;

        this.frame = frame;
        frame.getContentPane().removeAll();

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BGCOLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 10, 10, 10));

        makeTable();
        JPanel returnPanel = GUI.getReturnPanel(frame, app);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(returnPanel, BorderLayout.NORTH);
        frame.add(panel);

        GUI.resetFrame(frame);
        
    }

    // MODIFIES: this
    // EFFECTS: Initializes the scroll pane 
    public void makeTable() {
        String[] columns = {"ID", "Name", "Country Code", "Continent", "Population", "Size"};
    
        // Converts countries to Object[][]
        ArrayList<Country> countryList = app.getAllCountries();
        Object[][] data = new Object[countryList.size()][6];
    
        for (int i = 0; i < countryList.size(); i++) {
            Country c = countryList.get(i);
            data[i][0] = i + 1;
            data[i][1] = c.getName();
            data[i][2] = c.getCountryCode();
            data[i][3] = c.getContinent();
            data[i][4] = c.getPopulation();
            data[i][5] = c.getSize();
        }
    
    
        JTable table = new JTable(data, columns);
        table.setEnabled(false);
        scrollPane = new JScrollPane(table);
    }
}
