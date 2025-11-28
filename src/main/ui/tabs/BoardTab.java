package ui.tabs;

import java.awt.*;

import javax.crypto.spec.PBEKeySpec;
import javax.swing.*;

import java.util.List;
import java.util.Scanner;

import model.TravelBoard;
import model.Category;
import model.Pin;

import ui.VanExUI;

// The board tap reprents the board in travelBoard where users can see all the locations
// they have added and also view locations by category
public class BoardTab extends Tab {

    private JTextArea currentLocation;
    private JPanel boardPanel;
    private JTextArea locationByCategories;

    //MODIFIES: this
    //EFFECTS: constructs a board tab with buttons and filters
    public BoardTab(VanExUI controller) {
        super(controller);

        //JPanel mainPanel = new JPanel();
        // mainPanel.add(displayLocations());
        this.add(displayLocations());
        this.add(displayLocationsByCategory());
        this.add(quitButton());
    }

    //MODIFIES: this
    //EFFECTS: displays all locations added by user with their title, 
    //          cateogry and rating when view All button is clicked
    private JPanel displayLocations() {
        boardPanel = new JPanel();
        currentLocation = new JTextArea();
        boardPanel.setLayout(new BoxLayout(boardPanel, BoxLayout.Y_AXIS));

        JButton viewAllBtn = new JButton("View All Locations");
        viewAllBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewAllBtn.addActionListener(e -> handleViewButton());
        boardPanel.add(viewAllBtn);

        currentLocation.setAlignmentX(CENTER_ALIGNMENT);
        currentLocation = new JTextArea(5, 30);
        currentLocation.setEditable(false);
        boardPanel.add(new JScrollPane(currentLocation));
        

        boardPanel.add(currentLocation);

        boardPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        return boardPanel;
    }

    //EFFECTS: prints all the locations in the travelBoard when viewAllBtn is clicked
    private void handleViewButton() {
        List<Pin> locations = getController().getTravelBoard().getLocations();

        if (locations.isEmpty()) {
            currentLocation.setText("No locations added!");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Pin p : locations) {
                sb.append("Location: " + p.getName() + " Category: " + p.getCategory() + " Rating: " + p.getRating());
                sb.append("\n");    
                // System.out.println("Location: " + p.getName() 
                //         + " Category: " + p.getCategory() + " Rating: " + p.getRating());
               
            }
            currentLocation.setText(sb.toString());
        }
    }

    //EFFECTS: creates filter button that filters locations based on category of the location
    private JPanel displayLocationsByCategory() {

        JButton viewCategoryBtn = new JButton("View by Category");
        viewCategoryBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        boardPanel.add(viewCategoryBtn);

        JComboBox<Category> categoryBox = new JComboBox<>(Category.values());
        categoryBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        boardPanel.add(categoryBox);

        locationByCategories = new JTextArea(5,20);
        boardPanel.add(locationByCategories);

        locationByCategories.setEditable(false);
        boardPanel.add(new JScrollPane(locationByCategories));
        
        viewCategoryBtn.addActionListener(e -> {
            Category selectedCategory = (Category) categoryBox.getSelectedItem();
            handleViewCategoryBtn(selectedCategory);
        });

        return boardPanel;
    }

    // REQUIRES: category for which the user wants locations
    // EFFECTS: displays all the locations for the specific category when viewCategoryButton is clicked
    private void handleViewCategoryBtn(Category cat) {

        List<Pin> specificLocations = getController().getTravelBoard().getPinOfType(cat);

        if (specificLocations.isEmpty()) {
            locationByCategories.setText("No locations in this category!");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Pin p : specificLocations) {
                sb.append("Location: " + p.getName() + " Category: " + p.getCategory() + " Rating: " + p.getRating());
                sb.append("\n");    
               
            }
            locationByCategories.setText(sb.toString());
        }
    }
}
