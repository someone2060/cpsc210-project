package persistence;

import java.io.*;
import java.util.List;

import org.json.JSONArray;

import model.Course;

/**
 * Represents a writer that writes JSON representation of workroom to file.
 * Based on the JsonSerializationDemo repo provided in the Phase 1 description.
 */
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of course list to file
    public void write(List<Course> courses) {
        JSONArray json = new JSONArray();
        for (Course c : courses) {
            json.put(c.toJson());
        }
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}

