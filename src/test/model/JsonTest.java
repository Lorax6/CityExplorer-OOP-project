package model;

import model.Category;
import model.Pin;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    //REFERENCED CODE FROM JsonSerializationDemo

    protected void checkPin(String name, Category category, double rating,boolean hasVisited,Pin p) {
        assertEquals(name, p.getName());
        assertEquals(category, p.getCategory());
        assertEquals(rating, p.getRating());
        assertEquals(hasVisited, p.getVisited());
    }
}
