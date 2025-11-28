package ui;

import java.awt.BorderLayout;
import java.awt.LayoutManager;

import javax.swing.*;

import model.Category;
import model.Pin;
import model.TravelBoard;
import persistance.JsonReader;
import persistance.JsonWriter;
import ui.tabs.BoardTab;
import ui.tabs.CreateTab;
import ui.tabs.HomeTab;
import ui.tabs.Tab;

public class VanExUI extends JFrame {

    public static final int HOME_TAB_INDEX = 0;
    public static final int CREATE_TAB_INDEX = 1;
    public static final int BOARD_TAB_INDEX = 2;
    public static final int WIDTH = 600;
    public static final int HEIGHT = 500;

    private TravelBoard tb;
    private JTabbedPane sidebar;


    public static void main(String[] args) {
        new VanExUI();
    }

    //EFFECTS: constructs a GUI travelBoard console with 3 tabs 
    public VanExUI() {
        super("Tia's travelBoard");
        setSize(WIDTH,HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        tb = new TravelBoard("Tia's travelBoard");

        sidebar = new JTabbedPane();
        sidebar.setTabPlacement(JTabbedPane.LEFT);
        
        setupTabs();
        add(sidebar);

        setVisible(true);
    }

    //EFFECTS: returns vanEx object controlled by this UI
    public TravelBoard getTravelBoard() {
        return tb;
    }

    //MODIFIES: this
    //EFFECTS: adds home tab, create tab and board tab to this UI
    private void setupTabs() {
        //JTabbedPane tabbedPane = new JTabbedPane();

        JPanel homeTab = new HomeTab(this);
        JPanel createTab = new CreateTab(this);
        JPanel boardTab = new BoardTab(this);

        sidebar.add(homeTab, HOME_TAB_INDEX);
        sidebar.setTitleAt(HOME_TAB_INDEX, "Home");

        sidebar.add(createTab,CREATE_TAB_INDEX);
        sidebar.setTitleAt(CREATE_TAB_INDEX, "Create");

        sidebar.add(boardTab,BOARD_TAB_INDEX);
        sidebar.setTitleAt(BOARD_TAB_INDEX, "Board");

    }
    
    //EFFECTS: returns sidebar in panel
    public JTabbedPane getTabbedPane() {
        return sidebar;
    }

    //REQUIRES: tb != null;
    //EFFECTS: sets the current this travelBoard to the given travelBoard (for load and save)
    public void setTravelBoard(TravelBoard tb) {
        this.tb = tb;
    }

   


}
