package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistance.Writeable;


//Represents the board with a list of visited locations and locations the wants to visit
public class TravelBoard implements Writeable {
    //REFERENCED CODE FROM JsonSerializationDemo

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    private String name;
    private List<Pin> myBoard; // board with locations the user has already visited

    //EFFECTS: Constructs an empty list of pins
    public TravelBoard(String name) {
        myBoard = new ArrayList<Pin>();
        this.name = name;
        EventLog.getInstance().logEvent(new Event("New travel board created: " + this.getName()));
    }

    //getters
    //EFFECTS: returns the number of places in Vancouver 
    public int getNumLocations() {
        return myBoard.size();
    }

    public String getName() { 
        return name;
    }

    //REQUIRES: Non-empty location name 
    //MODIFIES: this
    //EFFECTS: adds location to the corresponding list and category if it's not already in the list; 
    //         if location is to be added in the wishlist, visited is set to false. 
    //         Returns false if location already exists in the list, true otherwise
    public boolean addLocation(Pin pin) {

        for (Pin p: myBoard) {
            if  (p.getName().equals(pin.getName())) {
                return false;
            }
        }
        myBoard.add(pin);
        EventLog.getInstance().logEvent(new Event("Added " + pin.getName() + " with rating " + pin.getRating()));
        return true;
    }


    //EFFECTS: returns all Pins(locations with rating, pricing and category) in the corresponding list
    public List<Pin> getLocations() {
        EventLog.getInstance().logEvent(new Event("Getting all locations from travel board"));
        return myBoard;
        
    }

    //EFFECTS: returns all locations that haven't been visited  - wishlist
    public List<Pin> getLocationsNotVisited() { 
        List<Pin> wishlist = new ArrayList<>();
        for (Pin p: myBoard) {
            if (!p.getVisited()) { 
                wishlist.add(p);
            }
        }
        return wishlist;
    }

    //REQUIRES: non-emtpy string, non-empty list
    //MODIFIES: this
    //EFFECTS: removes the given location/pin from the given list. 
    //Returns true if successful; false otherwise
    public boolean removeLocation(String name) {
        for (Pin locn: myBoard) { 
            if (locn.getName().equals(name)) {
                myBoard.remove(locn);
                EventLog.getInstance().logEvent(new Event("Removed  " + locn.getName()));
                return true;
            }
        }
        return false;
    } 
    

    //REQUIRES: non-empty TravelBoard list
    //EFFECTS: displays the pins for the specific cateogry with title,pricing and rating
    public List<Pin> getPinOfType(Category type) {

        List<Pin> specificList = new ArrayList<>();

        for (Pin p : myBoard) {
            if (p.getCategory() == type) {
                specificList.add(p);
            }
        }
        EventLog.getInstance().logEvent(new Event("Getting locations in " + type.toString() + " category" ));
        return specificList;
    }

    //REQUIRES: name has a non-zero length, rating >= 0
    //MODIFIES: rating of the given location
    //EFFECTS: sets the rating of the given location to the given rating
    public boolean setRating(String name,double rating) {
        for (Pin locn: myBoard) {
            if (locn.getName().equals(name)) {
                locn.setRating(rating);
                EventLog.getInstance().logEvent(new Event("Set rating of " + rating  + " for " + locn.getName()));
                return true;
            }
        }
        return false;
    }

    @Override
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("locations", pinsToJson());
        EventLog.getInstance().logEvent(new Event("Saved data to json file"));
        return json;

    }

     // EFFECTS: returns pins in this travelBoard as a JSON array
    private JSONArray pinsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Pin p : myBoard) {
            jsonArray.put(p.toJson());
        }

        return jsonArray;
    }


}
