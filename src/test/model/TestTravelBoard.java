package model;

//import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.util.List;

import org.junit.jupiter.api.Test;       
import org.junit.jupiter.api.BeforeEach;

public class TestTravelBoard {
    public TravelBoard tb;
    public List<Pin> resultWishList, resultVisited;
    public Pin locPinV,locPinW;
    @BeforeEach
    void runBefore(){
        tb = new TravelBoard();
    }

    @Test
    public void testConstructor(){
        assertEquals(0, tb.getNeedToVisit());
        assertEquals(0, tb.getVisited());
        resultWishList = tb.getLocations("w");
        resultVisited = tb.getLocations("v");

        assertTrue(resultWishList.isEmpty());
        assertTrue(resultVisited.isEmpty());
    }

    @Test 
    void testAddDiffLocationsTo2Lists(){
        assertTrue(tb.addLocation("Lynn Canyon", Category.PARK, "v"));
        assertTrue(tb.addLocation("Kitsilano", Category.BEACH, "w"));

        resultVisited = tb.getLocations("v");
        resultWishList = tb.getLocations("w");

        locPinV = resultVisited.get(0);
        assertEquals("Lynn Canyon", locPinV.getName());

        locPinW = resultWishList.get(0);
        assertEquals("Kitsilano", locPinW.getName());
    }

    @Test 
    void testAddSameLocationTo1List(){
        assertTrue(tb.addLocation("Paris Baguette", Category.CAFE, "w"));

        assertFalse(tb.addLocation("Paris Baguette", Category.CAFE, "w"));
 
        assertEquals(1,tb.getNeedToVisit());
    }

    @Test
    void testAddSameLocationTo2Lists(){
        tb.addLocation("The Keg", Category.RESTUARANT, "v");
        tb.addLocation("The Keg", Category.RESTUARANT, "w");
        resultVisited = tb.getLocations("v");
        resultWishList = tb.getLocations("w"); 

        locPinV = resultVisited.get(0);
        locPinW = resultVisited.get(0);

        assertEquals(locPinV.getName(), "The Keg");
        assertEquals(locPinW.getName(), "The Keg");
    }

    @Test
    void testSetRating(){
        tb.addLocation("Lynn Canyon", Category.PARK, "v");
        tb.addLocation("The Keg", Category.RESTUARANT, "w");

        assertTrue(tb.setRating("Lynn Canyon", 4.5, "v"));
        assertFalse(tb.setRating("Stanley Park", 3.5, "v"));

        assertTrue(tb.setRating("The Keg", 5, "w"));
        resultVisited = tb.getLocations("v");

        locPinV = resultVisited.get(0);
        assertEquals(4.5, locPinV.getRating());

        resultWishList = tb.getLocations("w");
        locPinW = resultWishList.get(0);
        assertEquals(5, locPinW.getRating());
    }

    @Test
    void testGetPinOfType(){
        tb.addLocation("The Keg", Category.RESTUARANT, "v");
        tb.addLocation("Lynn Canyon", Category.PARK, "v");
        tb.addLocation("Kitsilano", Category.BEACH, "v");
        tb.addLocation("Shawn Mendes Concert", Category.EVENT, "v");
        tb.addLocation("Stanley Park", Category.PARK, "v");
      
        resultVisited = tb.getPinOfType(Category.PARK, "v");

        assertEquals(Category.PARK,resultVisited.get(0).getCategory());
        assertEquals(Category.PARK,resultVisited.get(1).getCategory());

        tb.addLocation("Paris Baguette", Category.CAFE, "w");
        tb.addLocation("White Spot", Category.RESTUARANT, "w");
        tb.addLocation("Garry Point", Category.PARK, "w");
        tb.addLocation("BigWay Hotpot", Category.RESTUARANT, "w");
       

        resultWishList = tb.getPinOfType(Category.RESTUARANT, "w");
        assertEquals(Category.RESTUARANT, resultWishList.get(0).getCategory());
        assertEquals(Category.RESTUARANT, resultWishList.get(1).getCategory());


    }
}
