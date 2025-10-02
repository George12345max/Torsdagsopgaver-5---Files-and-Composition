package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Cafe {
    // private attribute
    private ArrayList<String> coffeeMenu = new ArrayList<>();

    // getter method
    public ArrayList<String> getCoffeeMenu() {
        return coffeeMenu;
    }

    // method to load coffee names from the file
    public void loadMenuData() {
        try {
            File file = new File("coffees.txt"); // file in project root
            Scanner scan = new Scanner(file);

            while (scan.hasNextLine()) {
                coffeeMenu.add(scan.nextLine()); // add each line to the list
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Check path and filename");
        }
    }
}
