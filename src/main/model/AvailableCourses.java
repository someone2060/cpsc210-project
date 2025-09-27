package model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import persistence.JsonReader;

/**
 * A singleton that stores all valid courses that are needed for any specialization.
 * Currently only stores courses required for CPSC, MATH, and PHYS.
 */
public class AvailableCourses {

    private static AvailableCourses singleton;

    private static List<Course> courses;

    // MODIFIES: this
    // EFFECTS: initializes with list of available courses,
    //          sorted by name then id
    private AvailableCourses() throws InvalidInputException, IOException {
        courses = new ArrayList<>();

        JsonReader reader = new JsonReader("./data/availableCourses.json");

        courses = reader.readCourses();
    }

    // EFFECTS: returns the single instance of AvailableCourses
    public static AvailableCourses getInstance() throws InvalidInputException, IOException {
        if (singleton == null) {
            singleton = new AvailableCourses();
        }
        return singleton;
    }

    // EFFECTS: tries to find course with matching name and id,
    //          throws CourseNotFoundException otherwise
    public static Course findCourse(String name, int id) throws CourseNotFoundException {
        for (Course c : courses) {
            if (c.getName().equals(name) && c.getId() == id) {
                return c;
            }
        }

        throw new CourseNotFoundException();
    }
    
    // EFFECTS: if string is not in format "XXXX000" (case insensitive)
    //          throws InvalidInputException,
    //          if given course is not in AvailableCourses
    //          throws CourseNotFoundException,
    //          otherwise returns a course with matching name and id
    public static Course stringToCourse(String s) throws InvalidInputException, CourseNotFoundException {
        if (s.length() != 7) {
            throw new InvalidInputException();
        }

        String name = s.substring(0, 4).toUpperCase();
        String idStr = s.substring(4);
        int id;

        try {
            id = Integer.valueOf(idStr);
        } catch (NumberFormatException e) {
            throw new InvalidInputException();
        }

        return findCourse(name, id);
    }
}
