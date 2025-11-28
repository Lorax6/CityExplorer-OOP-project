package ui.tabs;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import model.Category;
import model.Pin;
import ui.ButtonNames;
import ui.VanExUI;

public class CreateTab extends Tab {

    private JLabel ratingValueLabel;    
    private JTextField nameField;
    private JComboBox<Category> categoryBox;
    private JRadioButton yesButton;
    private JRadioButton noButton;
    private JSlider ratingSlider;
    private JLabel statusLabel;

    //MODIFIES: this
    //EFFECTS: creates create tab with buttons to add a location
    public CreateTab(VanExUI controller) {
        super(controller);
        this.add(addToPanel());
    }

    // EFFECTS: adds the individual components to panel
    private JPanel addToPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(locationDetails());
        panel.add(quitButton());
        return panel;
    }

    //MODIFIES: this
    // EFFECTS: gets the name,cateogry and visited status of the location 
    private JPanel locationDetails() {
        JPanel locationPanel = new JPanel();
        locationPanel.setLayout(new BoxLayout(locationPanel, BoxLayout.Y_AXIS)); 

        JLabel title = new JLabel(ButtonNames.ADDLOCATION.getValue());
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        locationPanel.add(title);

        locationPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel name = new JLabel("Name: ");
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        locationPanel.add(name);
        nameField = new JTextField(20);
        locationPanel.add(nameField);

        locationPanel.add(categoryPanel());
        locationPanel.add(visitedPanel());

        locationPanel.add(makeRatingSlider());

        statusLabel = new JLabel(" ");
        locationPanel.add(placeAddButton());
       
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        locationPanel.add(statusLabel);

        return locationPanel;
    }

    //MODIFIES: this
    //EFFECTS: constructs a category panel with all the different categories 
    private JPanel categoryPanel() {

        JPanel categoryPanel = new JPanel();
        JLabel category = new JLabel("Category: ");
        category.setAlignmentX(Component.CENTER_ALIGNMENT);
        categoryPanel.add(category);

        categoryBox = new JComboBox<>(Category.values());
        categoryBox.setPreferredSize(new Dimension(70,25));
        categoryPanel.add(categoryBox);

        return categoryPanel;
    }
    
    // MODIFIES: this
    //EFFECTS: adds buttons to determine if a location is visited or not
    private JPanel visitedPanel() {
        JPanel visitedPanel = new JPanel();
        JLabel visited = new JLabel("Visited?");
        visited.setAlignmentX(LEFT_ALIGNMENT);
        setRadioButtons();
        visitedPanel.add(visited);
        visitedPanel.add(yesButton);
        visitedPanel.add(noButton);
        return visitedPanel;
    }

    // MODIFIES: this
    // EFFECTS: set radio buttons for visited/not visted 
    
    private void setRadioButtons() {
        ButtonGroup visitedButtonGroup = new ButtonGroup();
        yesButton = new JRadioButton("Yes");
        noButton = new JRadioButton("No (Wishlist)");
        visitedButtonGroup.add(yesButton);
        visitedButtonGroup.add(noButton);
        yesButton.setSelected(true);
    }

    // MODIFIES: this
    //EFFECTS: adds a slider with rating of the visited location
    private JPanel makeRatingSlider() {
        JPanel ratingPanel = new JPanel();

        JLabel rating = new JLabel("Rating: ");
        ratingSlider = new JSlider(0,10,0);
        ratingSlider.setMajorTickSpacing(2);
        ratingSlider.setMinorTickSpacing(1);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setPaintLabels(true);
        ratingSlider.setPreferredSize(new Dimension(200,50));
        ratingSlider.addChangeListener(new RatingSliderListener());

        ratingPanel.add(rating);
        ratingPanel.add(ratingSlider);

        return ratingPanel;
    }


    // MODIFIES: this
    //EFFECTS: adds add location button to the main panel and adds a new location to the travel board
    private JButton placeAddButton() {
        JButton addBtn = new JButton("Add Location");
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.addActionListener(e -> handleAddLocation());
        return addBtn;
    }

    // MODIFIES: this
    //EFFECTS: notifies the user that location has been added to confirm when add location is clicked
    private void handleAddLocation() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            statusLabel.setText("Please enter a name");
        }

        Pin newPin = createPin();
        boolean success = getController().getTravelBoard().addLocation(newPin);
        
        if (success) {
            statusLabel.setText("Added location.");
            //successMessage(newPin);
        } else {
            statusLabel.setText("Location already exists!");
        }
       
    }

    // MODIFIES: this
    //EFFECTS: makes a pin with the given user input
    private Pin createPin() {
        Category cat = (Category) categoryBox.getSelectedItem();
        boolean vis = yesButton.isSelected();
        double rating = ratingSlider.getValue();

        Pin newPin = new Pin(nameField.getText().trim(), cat, vis);
        newPin.setRating(rating);
        return newPin;

    }

    //EFFECTS: prints out success message if location is added to travel board
    // private void successMessage(Pin newPin) {
    //     statusLabel.setText("Added: " + newPin.getName() + " with rating " + newPin.getRating());
    // }

    //listener for rating slider to update the rating value
    private class RatingSliderListener implements ChangeListener {

        @Override
        public void stateChanged(ChangeEvent e) {
            JSlider slider = (JSlider) e.getSource();
            if (!slider.getValueIsAdjusting()) {
                int value = slider.getValue();
                ratingValueLabel.setText(String.valueOf(value));
            }
        }
    }
    
}
