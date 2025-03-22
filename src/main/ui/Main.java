package ui;

import java.util.Scanner;

import ui.gui.GUI;

// Represents the selection between Terminal game and the GUI-
public class Main {
    public static void main(String[] args) throws Exception {
        
        System.out.print("Type 1 for terminal, 2 for GUI: ");

        new GUI();

        // while (true) {
        //     Scanner s = new Scanner(System.in);
        //     String input = s.nextLine();
        //     if (input.equals("1")) {
        //         new App();
        //         break;
        //     } else if (input.equals("2")) {
        //         new GUI();
        //         break;
        //     } else {
        //         System.out.println("Invalid command, please try again.");
        //     }
        // }
    }
}
