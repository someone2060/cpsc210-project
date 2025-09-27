package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

import model.AvailableCourses;
import model.Course;
import model.CourseRequirement;
import model.CourseRequirementBuilder;
import model.Specialization;
import model.CourseRequirement.Connective;
import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;

/**
 * Represents a reader that reads workroom from JSON data stored in file.
 * Based on the JsonSerializationDemo repo provided in the Phase 1 description.
 */
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads course list from file and returns it;
    // throws IOException or InvalidInputException if an error occurs reading data from file
    public List<Course> readCourses() throws IOException, InvalidInputException {
        String jsonData = readFile(source);
        JSONArray jsonArray = new JSONArray(jsonData);
        return parseCourses(jsonArray);
    }

    // EFFECTS: reads specialization list from file and returns it;
    // throws IOException if an error occurs reading data from file
    public List<Specialization> readSpecializations() 
            throws IOException, JSONException, InvalidInputException, CourseNotFoundException {
        String jsonData = readFile(source);
        JSONArray jsonArray = new JSONArray(jsonData);
        return parseSpecializations(jsonArray);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses course list from JSON object and returns it
    private List<Course> parseCourses(JSONArray jsonArray) throws InvalidInputException {
        List<Course> out = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject crnt = jsonArray.getJSONObject(i);
            out.add(parseCourse(crnt));
        }
        return out;
    }

    // EFFECTS: parses course from JSON object, returning the created course
    private Course parseCourse(JSONObject jsonObject) throws InvalidInputException {
        String name = jsonObject.getString("name");
        int id = jsonObject.getInt("id");
        int credits = jsonObject.getInt("credits");
        return new Course(name, id, credits);
    }

    // EFFECTS: parses specialization list from JSONObject and returns it
    private List<Specialization> parseSpecializations(JSONArray jsonArray) 
            throws JSONException, InvalidInputException, CourseNotFoundException {
        List<Specialization> out = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject crnt = jsonArray.getJSONObject(i);
            out.add(parseSpecialization(crnt));
        }
        return out;
    }

    // EFFECTS: parses specialization from JSONObject, returning the created specialization
    private Specialization parseSpecialization(JSONObject jsonObject) 
            throws JSONException, InvalidInputException, CourseNotFoundException {
        String name = jsonObject.getString("name");
        String abbreviation = jsonObject.getString("abbreviation");
        CourseRequirementBuilder courseRequirementBuilder = parseCourseRequirement(
                jsonObject.getJSONObject("courseRequirement"));
        return new Specialization(name, abbreviation, courseRequirementBuilder);
    }

    // EFFECTS: parses course requirement from JSONObject, returning the created course requirement
    private CourseRequirementBuilder parseCourseRequirement(JSONObject jsonObject) 
            throws InvalidInputException, CourseNotFoundException {
        String connectiveStr = jsonObject.getString("connective");
        Connective connective;
        connective = connectiveStr.equals("AND") ? Connective.AND : Connective.OR;

        CourseRequirementBuilder courseRequirementBuilder = new CourseRequirementBuilder(connective);
        JSONArray jsonCourses = jsonObject.getJSONArray("courses");
        for (int i = 0; i < jsonCourses.length(); i++) {
            JSONObject crnt = jsonCourses.getJSONObject(i);
            String name = crnt.getString("name");
            int id = crnt.getInt("id");
            courseRequirementBuilder.addCourse(AvailableCourses.findCourse(name, id));
        }
        JSONArray jsonCourseRequirements = jsonObject.getJSONArray("courseRequirements");
        for (int i = 0; i < jsonCourseRequirements.length(); i++) {
            JSONObject crnt = jsonCourseRequirements.getJSONObject(i);
            courseRequirementBuilder.addCourseRequirement(new CourseRequirement(parseCourseRequirement(crnt)));
        }
        return courseRequirementBuilder;
    }
}
