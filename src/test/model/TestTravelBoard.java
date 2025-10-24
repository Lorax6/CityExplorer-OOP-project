package model;

//import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.util.List;

import org.junit.jupiter.api.Test;       
import org.junit.jupiter.api.BeforeEach;

public class TestTravelBoard {
    private TravelBoard tb;
    private List<Pin> resultWishList; 
    private List<Pin> resultVisited;
    private Pin locPinV;
    private Pin locPinW;

    @BeforeEach
    void runBefore() {
        tb = new TravelBoard("Tia's board");
        locPinV = new Pin("Lynn canyon", Category.PARK, true);
        locPinW = new Pin("Kitsilano", Category.BEACH, false);
    }

    @Test
    public void testConstructor() {
    //    assertEquals(0, tb.getNeedToVisit());
        assertEquals(0, tb.getNumLocations());
        resultVisited = tb.getLocations();

        assertTrue(resultVisited.isEmpty());
    }

    @Test 
    void testAddDiffLocationsTo2Lists() {
        assertTrue(tb.addLocation(locPinV));
        assertTrue(tb.addLocation(locPinW));

        resultVisited = tb.getLocations();
        resultWishList = tb.getLocationsNotVisited();

        locPinV = resultVisited.get(0);
        assertEquals("Lynn canyon", locPinV.getName());

        locPinW = resultWishList.get(0);
        assertEquals("Kitsilano", locPinW.getName());
    }

    @Test 
    void testAddSameLocationTo1List() {
        Pin p = new Pin("Paris Baguette", Category.CAFE, false);
        assertTrue(tb.addLocation(p));

        assertFalse(tb.addLocation(p));
 
        assertEquals(1,tb.getNumLocations());
    }

    
    @Test
    void testSetRating() { 
    //    Pin p1 = new Pin("Lynn Canyon", Category.PARK, true);
        Pin p2 = new Pin("The Keg", Category.RESTAURANT, false);
        tb.addLocation(locPinV);
        tb.addLocation(p2);

        assertTrue(tb.setRating("Lynn canyon", 4.5));
        assertFalse(tb.setRating("Stanley Park", 3.5));
        assertTrue(tb.setRating("The Keg", 5));

        resultVisited = tb.getLocations();

        Pin resultPin = resultVisited.get(0);
        assertEquals(4.5, resultPin.getRating());

       
        Pin resultPin2 = resultVisited.get(1);
        assertEquals(5, resultPin2.getRating());
    }

    @Test 
    void testRemoveLocation() {
        Pin p1 = new Pin("The Keg", Category.RESTAURANT, true);
        Pin p2 = new Pin("Lynn Canyon", Category.PARK, false);
        Pin p3 = new Pin("Kitsilano", Category.BEACH, true);
        Pin p4 = new Pin("Shawn Mendes Concert", Category.EVENT, false);
        Pin p5 = new Pin("Stanley Park", Category.PARK, true);

        tb.addLocation(p1);
        tb.addLocation(p2);
        tb.addLocation(p3);
        tb.addLocation(p4);
        tb.addLocation(p5);

        List<Pin> result = tb.getLocations();

        assertEquals(5, result.size());

        assertTrue(tb.removeLocation("Kitsilano"));
        assertEquals(4, result.size());
        assertFalse(result.contains(p3));

        assertFalse(tb.removeLocation("Joffre Lake")); // not in tb 
        
    }

    @Test
    void testGetPinOfType() {

        Pin p1 = new Pin("The Keg", Category.RESTAURANT, true);
        Pin p2 = new Pin("Lynn Canyon", Category.PARK, false);
        Pin p3 = new Pin("Kitsilano", Category.BEACH, true);
        Pin p4 = new Pin("Shawn Mendes Concert", Category.EVENT, false);
        Pin p5 = new Pin("Stanley Park", Category.PARK, true);
        tb.addLocation(p1);
        tb.addLocation(p2);
        tb.addLocation(p3);
        tb.addLocation(p4);
        tb.addLocation(p5);
      
        resultVisited = tb.getPinOfType(Category.PARK);

        assertEquals(Category.PARK,resultVisited.get(0).getCategory());
        assertEquals(Category.PARK,resultVisited.get(1).getCategory());

    }
}
