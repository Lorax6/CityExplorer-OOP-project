package ui;

import java.util.List;
import java.util.Scanner;

import model.TravelBoard;
import model.Category;
import model.Pin;

//VanEx application that asks the user for input, heavily referenced TellerApp.java for console interaction
public class VanExApp {

    private TravelBoard tb; 
    private Scanner input;
    private List<Pin> locations;

    //EFFECTS: runs the VanEx application
    public VanExApp() {
        runVanEx();
    }

    //MODIFIES:this
    //EFFECTS: processes user input
    private void runVanEx() {

        boolean continueExploring = true;
        String choice = null;

        init();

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

    //MODIFIES: this
    //EFFECTS: processes user command
    private void processesInputs(String choice) {
        if (choice.equals("a")) {
            addLocation();
        } else if (choice.equals("g")) {
            getLocations();
        } else if (choice.equals("t")) {
            getLocationOfType();
        } else if (choice.equals("r")) {
            setRating();
        } else {
            System.out.println("Selection not valid");
        }
    }

    //MODIFIES: this
    //EFFECTS: initializes a travel board
    private void init() {

        tb = new TravelBoard();
        input = new Scanner(System.in);

    }

    //EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\n Select from:");
        System.out.println("\ta -> add a location");
        System.out.println("\tg -> get locations");
        System.out.println("\tt -> get a location from specific category");
        System.out.println("\tr -> set a rating for an existing location \n");
        System.out.println("\tq -> quit");
    }


    //MODIFIES: this
    //EFFECTS: adds a location to the travelBoard
    private void addLocation() {

        System.out.println("Enter the name of the location: ");
        input.nextLine();
        String name = input.nextLine();

        displayCategory();
        System.out.println("Enter the category of the location: ");

        String type = input.next();
        type = type.toLowerCase();

        System.out.println("Enter 'v' if you have already visited this place.");
        System.out.println("Enter 'w' if you would like to add it to your wishlist.");

        String list = input.next();
        list = list.toLowerCase();

        Category category = getCategory(type);

        if (tb.addLocation(name, category, list)) {
            System.out.println("Location: " + name + " has been added to your board!");
        } else {
            System.out.println("Error!");
        }

    }

    //EFFECTS: displays all the locations of the given list with name,Category and rating
    private void getLocations() {
         
        System.out.println("Enter 'v' if you would like to get a list of locations you visited.");
        System.out.println("Enter 'w' if you would like to get locations from your wishlist");

        String list = input.next();
        list = list.toLowerCase();

        locations = tb.getLocations(list);

        if (!locations.isEmpty()) {
            for (Pin p:locations) {
                System.out.println("Location: " + p.getName() + " Category: " 
                            + p.getCategory() + " Rating: " + p.getRating());
            }
        } else {
            System.out.println("No locations in this list!");
        }

    }

    //EFFECTS: displays the locations in a specific category
    private void getLocationOfType() {

        System.out.println("Enter the category of the locations: ");

        displayCategory();

        String type = input.next();
        type = type.toLowerCase();

        Category category = getCategory(type);

        System.out.println("Enter 'v' if you would like to get a list of locations you visited.");
        System.out.println("Enter 'w' if you would like to get locations from your wishlist");

        String list = input.next();
        list = list.toLowerCase();

        locations = tb.getLocations(list);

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

        System.out.println("In which list would like to record your rating? ");
        System.out.println("Enter 'v' for locations you visited.");
        System.out.println("Enter 'w' for locations from your wishlist");

        String list = input.next();

        System.out.println("Enter the location you want to set the rating for: ");
        input.nextLine();
        String loc = input.nextLine();

        System.out.println("Enter your rating: ");
        double rating = input.nextDouble();

        if (tb.setRating(loc, rating, list)) {
            System.out.println("Set rating: " + rating + " for " + loc);
        } else {
            System.out.println("Unable to set rating. Please try again");
        }


    }

    //EFFECTS: displays all the Categories for the user to choose from
    private void displayCategory() {
        System.out.println("Categories: ");
        System.out.println("\tc -> CAFE");
        System.out.println("\tr -> RESTAURANT");
        System.out.println("\tb -> BEACH");
        System.out.println("\tp -> PARK");
        System.out.println("\te -> EVENT");
        System.out.println("\to -> OTHER");
    }

    //EFFECTS: returns the category corresponding to the input
    private Category getCategory(String type) {
        Category category = null;

        switch (type) {
            case "c":
                category = Category.CAFE;
                break;
                
            case "r":
                category = Category.RESTUARANT;
                break;

            case "b":
                category = Category.BEACH;
                break;

            case "e":
                category = Category.EVENT;
                break;

            case "p":
                category = Category.PARK;
                break;

            case "o":
                category = Category.OTHER;
                break;
        }

        return category;
    }
}
