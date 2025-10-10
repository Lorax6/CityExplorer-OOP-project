package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestPin {
    
    private Pin testPin;

    @BeforeEach
    void runBefore() {
        testPin = new Pin("Lynn Canyon", Category.PARK,true);
    }

    @Test
    void testConstructor() {
        assertEquals(Category.PARK, testPin.getCategory());
        assertEquals("Lynn Canyon", testPin.getName());
        assertFalse(testPin.getVisited());
    }

    @Test
    void testPricing(){
        testPin.setPricing(10,20);
        assertEquals(10, testPin.getPricing());

    }

    @Test
    void testSetCategory(){
        testPin.setCategory(Category.RESTUARANT);
        assertEquals(Category.RESTUARANT, testPin.getCategory());
    }

    @Test
    void testSetVisited(){
        testPin.setVisitied(true);
        assertEquals(true, testPin.getVisited());
        testPin.setVisitied(true);
        assertEquals(true, testPin.getVisited());
    }
}
