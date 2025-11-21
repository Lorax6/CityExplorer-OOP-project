package ui.tabs;

import javax.swing.*;

import ui.ButtonNames;
import ui.VanExUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class HomeTab extends Tab {

    private static final String USER_BOARD = "Tia's travel board";
    private static final String INIT_GREETING = "Let's get travelling";

    private JLabel greeting;
    private JLabel userGreet;
    private JLabel statusMessage;
    private JTextArea statusText;
    private JScrollPane statusPane;

    //EFFECTS: constructs a home tab for console with buttons and a greeting
    public HomeTab(VanExUI controller) {
        super(controller);

       setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); 

        placeGreeting();
        placeStatButton();

        JPanel statusBlock = new JPanel();
        statusBlock.setLayout(new BoxLayout(statusBlock, BoxLayout.Y_AXIS));

        statusMessage = new JLabel("", JLabel.CENTER);
        statusPane = new JScrollPane(new JTextArea(6, 40));
        statusText = new JTextArea("", 6, 40);

        statusBlock.add(statusMessage);
        // statusBlock.add(statusPane);

        add(statusBlock);

    }

    //EFFECTS: creates greeting at top of console
    private void placeGreeting(){
        greeting = new JLabel(INIT_GREETING,JLabel.CENTER);
        greeting.setSize(WIDTH, HEIGHT / 3);
        this.add(greeting);
    }
    
    //EFFECTS: creates a stats button that shows current stats of the board
    private void placeStatButton() {
        JPanel statusBlock = new JPanel();
        JButton statusButton = new JButton(ButtonNames.STATS.getValue());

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

}
