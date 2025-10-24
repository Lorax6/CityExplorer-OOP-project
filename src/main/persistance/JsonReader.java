package persistance;


import model.Category;
import model.Pin;
import model.TravelBoard;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;


import org.json.*;
 

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    //REFERENCED CODE FROM JsonSerializationDemo

    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public TravelBoard read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseTravelBoard(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses travelboard from JSON object and returns it
    private TravelBoard parseTravelBoard(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        TravelBoard tb = new TravelBoard(name);
        addPins(tb, jsonObject);
        return tb;
    }

    // MODIFIES: tb
    // EFFECTS: parses pins from JSON object and adds them to travelBoard
    private void addPins(TravelBoard tb, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("locations");
        for (Object json : jsonArray) {
            JSONObject pin = (JSONObject) json;
            addPin(tb, pin);
        }
    }

    // MODIFIES: tb
    // EFFECTS: parses Pin from JSON object and adds it to travelboard
    private void addPin(TravelBoard tb, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Category category = Category.valueOf(jsonObject.getString("category")); 
        double rating = jsonObject.getDouble("rating");
        boolean visited = jsonObject.getBoolean("hasVisited");

        Pin p = new Pin(name, category, visited);
        p.setRating(rating);
        p.setVisited(visited);
        tb.addLocation(p);
    }

}
