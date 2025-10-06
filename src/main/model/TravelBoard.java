package model;

import java.util.List;

public class TravelBoard {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    private List<Pin> myBoard;
    private List<Pin> wishList;
    private int numVisited;

    //EFFECTS: Constructs an empty list of pins, both myBoard,wishList
    public TravelBoard(){
        //stub
    }

    //getters
    public int getVisited(){
        return 0;
    }

    //REQUIRES: Non-empty location name, type and visited status
    //MODIFIES: this
    //EFFECTS: adds the given location to the TravelBoard as a Pin
    public void addLocation(String name,Category type, boolean visited, List<Pin> list){
        //stub
    }

    //EFFECTS: displays the locations with titles
    public void displayLocations(){
        //stub
    }

    //REQUIRES: non-emtpy string, existing list
    //MODIFIES: this
    //EFFECTS: removes the given location/pin from the given list. 
    //Returns true if successful; false otherwise
    public boolean removeLocation(String name){
        return false;
    }

    //EFFECTS: returns the number of places visited in Vancouver for the given list of pins
    public int numVisited(){
        return 0;
    }

    //REQUIRES: existing list either myBoard or wishList
    //EFFECTS: displays all the pins in the given list along with title,category and rating
    public void displayPins(List<Pin> list){
        // stub
    }

    //REQUIRES: myBoard list -> visited places
    //MODIFIES: rating of the given location
    //EFFECTS: sets the rating of the given location to the given rating
    public void setRating(List<Pin> list, String name,double rating){
        //stub
    }


}
