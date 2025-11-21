package ui.tabs;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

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

public class CreateTab extends Tab{

    private static final int CENTER = SwingConstants.CENTER;
    private static final int TOP = SwingConstants.TOP;


    private JLabel ratingValueLabel;
    private JTextField nameField;
    private JComboBox<Category> categoryBox;
    private JRadioButton yesButton;
    private JRadioButton noButton;
    private JSlider ratingSlider;
    private JLabel statusLabel;


    //EFFECTS: creates create tab with buttons to add a location
    public CreateTab(VanExUI controller) {
        super(controller);
        //placeCreateButtons();

        //JTabbedPane tabbedPane = new JTabbedPane();
        //setLayout(new GridLayout(4,1));
        //this.add(createAddButton());

    }

    // EFFECTS: adds the individual components to a panel
    public JPanel addPanel() {
        return null;
    }

    // EFFECTS: gets the name,cateogry and visited status of the location
    public JPanel locationDetails() {
        return null;
    }

    // EFFECTS: set radio buttons for visited/not visted 
    public void setRadioButtons() {
        //stub
    }

    //EFFECTS: adds a slider with rating of the visited location
    public void makeRatingSlider() {
        //stub
    }

    //EFFECTS: makes a pin with the given user input
    private Pin createPin() {
        return null;
    }

    //EFFECTS: tells the user that location has been added to confirm
    private void handleSuccess(Pin newPin) {

    }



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
    
    

    //EFFECTS: creates add location, set rating and category for each location 
    // private void placeCreateButtons(){
    //     JPanel panel = new JPanel();

    //     panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    //     JLabel title = new JLabel("Add New Location");
    //     panel.add(title);
    // }

    /*private JPanel createAddButton() {
        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JLabel title = new JLabel("Add New Location");
        panel.add(title);
        
       
        JPanel namePanel = new JPanel();
        namePanel.add(new JLabel("Name:"));

        JTextField nameField = new JTextField(20);
        namePanel.add(nameField);
        panel.add(namePanel);
        
       
        JPanel categoryPanel = new JPanel();
        categoryPanel.add(new JLabel("Category:"));
        JComboBox<Category> categoryBox = new JComboBox<>(Category.values());
        categoryPanel.add(categoryBox);
        panel.add(categoryPanel);
        
    
        JPanel visitedPanel = new JPanel();
        visitedPanel.add(new JLabel("Visited?"));
        JRadioButton yesButton = new JRadioButton("Yes");
        JRadioButton noButton = new JRadioButton("No (Wishlist)");
        ButtonGroup visitedGroup = new ButtonGroup();
        visitedGroup.add(yesButton);
        visitedGroup.add(noButton);
        noButton.setSelected(true);
        
        visitedPanel.add(yesButton);
        visitedPanel.add(noButton);
        panel.add(visitedPanel);
        
        // Add button
        JButton addButton = new JButton("Add Location");
        addButton.setHorizontalAlignment(CENTER);
        addButton.setVerticalAlignment(TOP);
        panel.add(addButton);
        
        // Status label
        JLabel statusLabel = new JLabel(" ");
        panel.add(statusLabel);
        
        // Button action
        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                statusLabel.setText("Please enter a name");
                return;
            }
            
            Category category = (Category) categoryBox.getSelectedItem();
            boolean visited = yesButton.isSelected();
            
            Pin newPin = new Pin(name, category, visited);
            boolean success = getController().getTravelBoard().addLocation(newPin);
            
            if (success) {
                statusLabel.setText("Added: " + name);
                nameField.setText("");
            } else {
                statusLabel.setText("Location already exists!");
            }
        });
        
        return panel;

    }  */

    


}
