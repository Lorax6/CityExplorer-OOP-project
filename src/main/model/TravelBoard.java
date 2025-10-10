package model;

import java.util.ArrayList;
import java.util.List;


//Represents the board with a list of visited locations and locations the wants to visit
public class TravelBoard {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    private List<Pin> myBoard; // board with locations the user has already visited
    private List<Pin> wishList; // board with locations the user wants to visit

    //EFFECTS: Constructs an empty list of pins, both myBoard,wishList
    public TravelBoard() {
        myBoard = new ArrayList<Pin>();
        wishList = new ArrayList<Pin>();
    }

    //getters
    //EFFECTS: returns the number of places visited in Vancouver for the given list of pins
    public int getVisited() {
        return myBoard.size();
    }

    public int getNeedToVisit() {
        return wishList.size();
    }

    //REQUIRES: Non-empty location name 
    //MODIFIES: this
    //EFFECTS: adds location to the corresponding list and category if it's not already in the list; 
    //         if location is to be added in the wishlist, visited is set to false. 
    //         Returns false if location already exists in the list, true otherwise
    public boolean addLocation(String name,Category type,String list) {
    
        List<Pin> pinList = list.equals("w") ?  wishList : myBoard;
        
        Pin location = list.equals("w") ? new Pin(name, type, false) : new Pin(name, type, true);

        for (Pin p: pinList) {
            if  (p.getName().equals(name)) {
                return false;
            }
        }
        
        pinList.add(location);
        return true;
    }


    //EFFECTS: returns all Pins(locations with rating, pricing and category) in the corresponding list
    public List<Pin> getLocations(String list) {

        List<Pin> pinList = list.equals("w") ? wishList : myBoard;
        
        return pinList;
    }


    /*  
        //REQUIRES: non-emtpy string, non-empty list
        //MODIFIES: this
        //EFFECTS: removes the given location/pin from the given list. 
        //Returns true if successful; false otherwise
        public boolean removeLocation(String name,char list) {

            List<Pin> pinList = list == 'w' ? wishList: myBoard;

            for(Pin locn: pinList){ 
                if(locn.getName().equals(name)){
                    pinList.remove(locn);
                    return true;
                }
            }
            return false;
        } 
    */

    //REQUIRES: non-empty TravelBoard list
    //EFFECTS: displays the pins for the specific cateogry with title,pricing and rating
    public List<Pin> getPinOfType(Category type,String list) {

        List<Pin> specificList = new ArrayList<>();
        List<Pin> pinList = list.equals("w") ? wishList : myBoard;

        for (Pin p : pinList) {
            if (p.getCategory() == type) {
                specificList.add(p);
            }
        }
        return specificList;
    }

    //REQUIRES: name has a non-zero length, rating >= 0
    //MODIFIES: rating of the given location
    //EFFECTS: sets the rating of the given location to the given rating
    public boolean setRating(String name,double rating,String list) {

        List<Pin> pinList = list.equals("w") ? wishList : myBoard;

        for (Pin locn: pinList) {
            if (locn.getName().equals(name)) {
                locn.setRating(rating);
                return true;
            }
        }
        return false;
    }


}
