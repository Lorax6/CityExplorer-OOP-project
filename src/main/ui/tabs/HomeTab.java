package ui.tabs;

import javax.swing.*;
import java.util.List;

import model.TravelBoard;
import model.Category;
import model.Pin;


import persistance.JsonReader;
import persistance.JsonWriter;
import ui.ButtonNames;
import ui.VanExUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class HomeTab extends Tab {

    private static final String INIT_GREETING = "Let's explore!";
    private static final String IMAGE_FILE = "vanEX.png";

    private static final String JSON_STORE = "./data/travelBoardGUI.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;


    private JLabel greeting;
    private JLabel saveMessage;
    private JLabel loadMessage;
    private JLabel statusMessage;
    private JTextArea statusText;
    private JPanel statusBlock;

    //EFFECTS: constructs a home tab for console with buttons and a greeting
    public HomeTab(VanExUI controller) {
        super(controller);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); 

        placeGreeting();
        placeImage();

        statusBlock = new JPanel();
        statusMessage = new JLabel("");
        //statusText = new JTextArea("", 6, 40);

        add(statusBlock);
        placeSaveNLoadBtns();
        this.add(quitButton());

    }

    //EFFECTS: creates greeting at top of console
    private void placeGreeting() {
        greeting = new JLabel(INIT_GREETING);
     //   greeting.setSize(WIDTH, HEIGHT / 3);
        greeting.setAlignmentX(CENTER_ALIGNMENT);
        this.add(greeting);
    }


    //EFFECTS: adds a your next stop button that displays an image of the next spot when clicked 
    private void placeImage() {
        JButton surpriseBtn = new JButton(ButtonNames.NEXTSTOP.getValue());
        surpriseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        surpriseBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnPrsd = e.getActionCommand();
                if (btnPrsd.equals(ButtonNames.NEXTSTOP.getValue())) {
                    ImageIcon original = new ImageIcon(IMAGE_FILE);

                    int width = 400;
                    int height = 200;

                    Image scaled = original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    ImageIcon scaledIcon = new ImageIcon(scaled);

                    JLabel label = new JLabel();

                    //statusBlock.add(label);
                    statusBlock.revalidate();
                    statusBlock.repaint();

                    label.setIcon(scaledIcon);
                    statusBlock.add(label);

                    placeStaloadedTbutton();
                    statusBlock.add(statusMessage);

                }
            }
        });

        this.add(surpriseBtn);

    }


    //EFFECTS: creates a stats button that shows current stats of the board
    private void placeStaloadedTbutton() {
       // JPanel statusBlock = new JPanel();
        JButton statusButton = new JButton(ButtonNames.STATS.getValue());
        statusButton.setAlignmentX(CENTER_ALIGNMENT);

        statusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String buttonPressed = e.getActionCommand();
                if (buttonPressed.equals(ButtonNames.STATS.getValue())) {
                    int total = getController().getTravelBoard().getNumLocations();
                    int visited = total - (getController().getTravelBoard().getLocationsNotVisited().size());
                    int notVisited = getController().getTravelBoard().getLocationsNotVisited().size();

                    StringBuilder sb = new StringBuilder();
                    sb.append("Total places: " + total + "\n");
                    sb.append("Visited: " + visited + "\n");
                    sb.append("Wishlist: " + notVisited + "\n");

                    statusMessage.setText(sb.toString());
                }

            }
        });
        
        this.add(statusButton);
    }

    private void placeSaveNLoadBtns() {
        saveMessage = new JLabel(" ");
        saveMessage.setAlignmentX(Component.CENTER_ALIGNMENT);

        loadMessage = new JLabel("");
        loadMessage.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton saveBtn = new JButton("Save");
        saveBtn.setAlignmentX(CENTER_ALIGNMENT);
        saveBtn.addActionListener(e -> handleSave());

        JButton loadBtn = new JButton("Load");
        loadBtn.setAlignmentX(CENTER_ALIGNMENT);
        loadBtn.addActionListener(e -> handleLoad());

        this.add(saveBtn);
        this.add(saveMessage);
         
        this.add(loadBtn);
        this.add(loadMessage);
       
    }

    //EFFECTS: saves the data from travelBoard to json file when save button is clicked
    private void handleSave() {
        try {

            List<Pin> pins = getController().getTravelBoard().getLocations();
            if (pins.isEmpty()) {
                saveMessage.setText("Nothing to save!");
            } else {
                jsonWriter = new JsonWriter(JSON_STORE);
                jsonWriter.open();
                jsonWriter.write(getController().getTravelBoard());
                jsonWriter.close();

                saveMessage.setText("Travel board saved successfully!");
            } 
        } catch (Exception e) {
            saveMessage.setText("Error saving travel board.");
        }
    }

    //EFFECTS: loads the data from travelBoard to json file when load button is clicked
    private void handleLoad() {
        try {
            jsonReader = new JsonReader(JSON_STORE);
            TravelBoard loadedTb = jsonReader.read();
            getController().setTravelBoard(loadedTb);

            loadMessage.setText("Travel board has been loaded!");
        } catch (Exception e) {
            loadMessage.setText("Error loading travel board");
        }
    }


}
