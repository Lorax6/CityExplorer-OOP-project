package model;

import java.util.ArrayList;
import java.util.List;

public class TravelBoard {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    private List<Pin> myBoard;
    private List<Pin> wishList;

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

    public int getNeedToVisit(){
        return wishList.size();
    }

    //REQUIRES: Non-empty location name 
    //MODIFIES: this
    //EFFECTS: if location is not already there, adds the given location to the TravelBoard as a Pin
    public boolean addLocation(String name,Category type,char list){
    
        List<Pin> pinList = list == 'w' ? wishList: myBoard;
        
        Pin location = list == 'w' ? new Pin(name, type, false) : new Pin(name, type, true);

        for(Pin p: pinList){
            if(p.getName().equals(name)){
                return false;
            }
        }
        
        pinList.add(location);
        return true;
    }


    //EFFECTS: returns all Pins(locations with rating, pricing and category)
    public List<Pin> getLocations(char list){

        List<Pin> pinList = list == 'w' ? wishList: myBoard;
        
        return pinList;
    }


//     //REQUIRES: non-emtpy string, non-empty list
//     //MODIFIES: this
//     //EFFECTS: removes the given location/pin from the given list. 
//     //Returns true if successful; false otherwise
//     public boolean removeLocation(String name,char list) {

//         List<Pin> pinList = list == 'w' ? wishList: myBoard;

//         for(Pin locn: pinList){ 
//             if(locn.getName().equals(name)){
//                 pinList.remove(locn);
//                 return true;
//             }
//         }
//         return false;
//     }

    //REQUIRES: 
    //EFFECTS: displays the pins for the specific cateogry with title,pricing and rating
    public List<Pin> getPinOfType(Category type,char list){

        List<Pin> specificList = new ArrayList<>();
        List<Pin> pinList = list == 'w' ? wishList: myBoard;

        for(Pin p : pinList){
            if(p.getCategory() == type){
                specificList.add(p);
            }
        }
        return specificList;
    }

    //REQUIRES: myBoard list -> visited places
    //MODIFIES: rating of the given location
    //EFFECTS: sets the rating of the given location to the given rating
    public boolean setRating(String name,double rating,char list){

        List<Pin> pinList = list == 'w' ? wishList: myBoard;

        for(Pin locn: pinList){
            if(locn.getName().equals(name)){
                locn.setRating(rating);
                return true;
            }
        }
        return false;
    }


}
