package model;


import model.Category;
import model.Pin;
import model.TravelBoard;
import persistance.JsonReader;
import persistance.JsonWriter;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {
    //REFERENCED CODE FROM JsonSerializationDemo

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            TravelBoard tb = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }
     
    @Test
    void testReaderEmptyTravelBoard() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyTravelBoard.json");
        try {
            TravelBoard tb = reader.read();
            assertEquals("My board", tb.getName());
            assertEquals(0, tb.getNumLocations());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralTravelBoard() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralTravelBoard.json");
        try {
            TravelBoard tb = reader.read();

            assertEquals("Mia's wishlist", tb.getName());
            List<Pin> pins = tb.getLocations();
            assertEquals(3, pins.size());

            checkPin("paris baguette", Category.CAFE, 0, true, pins.get(0));
            checkPin("white spot", Category.RESTAURANT,2.0, false, pins.get(1));
            checkPin("Nitobe Garden", Category.PARK, 5, false, pins.get(2));

            List<Pin> pins2 = tb.getPinOfType(Category.PARK);
            checkPin("Nitobe Garden", Category.PARK, 5, false, pins2.get(0));



        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }


    /*
        "locations": [
         {
            "hasVisited": true,
            "name": "paris baguette",
            "rating": 0,
            "category": "CAFE"
        },
        {
            "hasVisited": false,
            "name": "white spot",
            "rating": 2.0,
            "category": "RESTAURANT"
        },
        {
            "hasVisited": false,
            "name": "Nitobe Garden",
            "rating": 5,
            "category": "PARK"
        }
    ],
    "name": "Mia's wishlist"
    
    
    */ 

}
