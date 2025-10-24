package model;

import model.Category;
import model.Pin;
import model.TravelBoard;
import persistance.JsonReader;
import persistance.JsonWriter;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest { 
    //REFERENCED CODE FROM JsonSerializationDemo

    @Test 
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            //pass
        }
    }

    @Test 
    void testWriterEmptyTravelBoard() {
        try {
            TravelBoard tb = new TravelBoard("My board");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyTravelBoard.json");
            writer.open();
            writer.write(tb);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyTravelBoard.json");
            tb = reader.read();
            assertEquals("My board", tb.getName());
            assertEquals(0, tb.getNumLocations());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        } 
    }

    @Test 
    void testWriterGeneralTravelBoard() {
        try {
            TravelBoard tb = new TravelBoard("My board");
            Pin p1 = new Pin("Nitobe Garden", Category.PARK, false);
            Pin p2 = new Pin("Paris Baguette", Category.CAFE, true);
            p2.setRating(4.5);

            Pin p3 = new Pin("Paris Baguette", Category.CAFE, true); //adding same location twice

            tb.addLocation(p1);
            tb.addLocation(p2);
            assertFalse(tb.addLocation(p3));

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralTravelBoard.json");
            writer.open();
            writer.write(tb);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralTravelBoard.json");
            tb = reader.read();

            assertEquals("My board", tb.getName());
            List<Pin> pins = tb.getLocations();
            assertEquals(2, pins.size());

            checkPin("Nitobe Garden", Category.PARK, 0, false, p1);
            checkPin("Paris Baguette", Category.CAFE, 4.5, true, p2);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
