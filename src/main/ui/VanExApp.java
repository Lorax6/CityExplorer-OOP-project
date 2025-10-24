package ui;

import java.util.List;
import java.util.Scanner;

import model.TravelBoard;
import model.Category;
import model.Pin;
import persistance.JsonReader;
import persistance.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


//VanEx application that asks the user for input, heavily referenced TellerApp.java for console interaction
//REFERENCED CODE FROM JsonSerializationDemo

public class VanExApp {

    private static final String JSON_STORE = "./data/travelBoard.json";
    private Scanner input;
    private TravelBoard tb; 
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    //EFFECTS: constructs travel board & runs the VanEx application
    public VanExApp() {
        input = new Scanner(System.in);
        tb = new TravelBoard("Kevin's travelBoard");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runVanEx();
    }

    //MODIFIES:this
    //EFFECTS: processes user input
    private void runVanEx() {

        boolean continueExploring = true;
        String choice = null;
        input = new Scanner(System.in);

        while (continueExploring) {
            displayMenu();
            choice = input.next();
            choice = choice.toLowerCase();

            if (choice.equals("q")) {
                continueExploring = false;
            } else {
                processesInputs(choice);
            }
        }

    }

    //EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\n Select from:");
        System.out.println("\ta -> add a location");
        System.out.println("\tp -> print locations");
        System.out.println("\tc -> get a location from specific category");
        System.out.println("\tr -> set a rating for an existing location \n");

        System.out.println("\ts -> save travel board to file");
        System.out.println("\tl -> load travel board from file \n");

        System.out.println("\tq -> quit");
    }

    //MODIFIES: this
    //EFFECTS: processes user command
    private void processesInputs(String choice) {
        if (choice.equals("a")) {
            addLocation();
        } else if (choice.equals("p")) {
            printLocations();
        } else if (choice.equals("c")) {
            printLocationOfType();
        } else if (choice.equals("r")) {
            setRating();
        } else if (choice.equals("s")) {
            saveTravelBoard();
        } else if (choice.equals("l")) {
            loadTravelBoard();
        } else {
            System.out.println("Selection not valid");
        }
    }

    //MODIFIES: this
    //EFFECTS: prompt user for name and category of location and adds to the travelBoard
    private void addLocation() {

        Category category = readCategory();
        System.out.println("Please enter the name of your location: ");
        input.nextLine();
        String name = input.nextLine();
        System.out.println(" \n Have you already visited this place?");
        System.out.println("Enter 'T' if you have 'F' if you haven't but would like to visit in the future");

        String visited = input.next();

        boolean hasVisited = visited.equalsIgnoreCase("t");

        Pin p  = new Pin(name, category, hasVisited);
        tb.addLocation(p);
    }

    //EFFCTS: prompts user to select category and returns it
    private Category readCategory() {
        System.out.println("Please select a category for your location");

        int menuLabel = 1;
        for (Category c: Category.values()) {
            System.out.println(menuLabel + ": " + c);
            menuLabel++;
        }

        int menuSelection = input.nextInt();
        return Category.values() [menuSelection - 1 ];
    }

    //EFFECTS: displays all the locations of the given list with name,Category and rating
    private void printLocations() {
                 
        List<Pin> locations = tb.getLocations();

        if (!locations.isEmpty()) {
            for (Pin p:locations) {
                System.out.println("Location: " + p.getName() + " Category: " 
                            + p.getCategory() + " Rating: " + p.getRating());
            }
        } else {
            System.out.println("No locations added.");
        }

    }

    //EFFECTS: displays the locations in a specific category
    private void printLocationOfType() {
        
        Category category = readCategory();

        List<Pin> locations = tb.getLocations();
        if (!locations.isEmpty()) {
            for (Pin p: locations) {
                if (p.getCategory().equals(category)) {
                    System.out.println("Location: " + p.getName() 
                            + " Category: " + p.getCategory() + " Rating: " + p.getRating());
                }
            }
        } else {
            System.out.println("No locations in this category!");
        } 

    }

    //MODIFIES: this
    //EFFECTS: sets rating for a specific location
    private void setRating() {

        System.out.println("Enter the location you want to set the rating for: ");
        input.nextLine();
        String loc = input.nextLine();

        System.out.println("Enter a rating between 0 and 5: ");
        double rating = input.nextDouble();

        if (tb.setRating(loc, rating)) {
            System.out.println("Set rating: " + rating + " for " + loc);
        } else {
            System.out.println("Unable to set rating. Please try again");
        }


    }
    
    // EFFECTS: saves travelBoard to file
    private void saveTravelBoard() {
        try {
            jsonWriter.open();
            jsonWriter.write(tb);
            jsonWriter.close();
            System.out.println("Saved " + tb.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads travel board from file
    private void loadTravelBoard() {
        try {
            tb = jsonReader.read();
            System.out.println("Loaded " + tb.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
