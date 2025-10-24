package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
        assertTrue(testPin.getVisited());
    }

    @Test
    void testSetRating() {
        testPin.setRating(4.5);
        assertEquals(testPin.getRating(),4.5,0);

    }

    @Test
    void testSetCategory() {
        testPin.setCategory(Category.RESTAURANT);
        assertEquals(Category.RESTAURANT, testPin.getCategory());
    }

    @Test
    void testSetVisited() { 
        testPin.setVisited(true);
        assertEquals(true, testPin.getVisited());
        testPin.setVisited(true);
        assertEquals(true, testPin.getVisited());
    }
}
