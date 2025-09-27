package model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import model.exception.SpecializationNotFoundException;
import persistence.JsonReader;

/**
 * A singleton that stores all valid specializations.
 * Currently only stores CPSC, MATH, and PHYS specializations.
 */
public class AvailableSpecializations {

    private static AvailableSpecializations singleton;

    private static List<Specialization> specializations;

    // MODIFIES: this
    // EFFECTS: initializes with list of available
    //          specializations sorted by name
    private AvailableSpecializations() throws CourseNotFoundException, InvalidInputException, IOException {
        AvailableCourses.getInstance();

        JsonReader reader = new JsonReader("./data/availableSpecializations.json");

        List<Specialization> temp = reader.readSpecializations();
        specializations = new ArrayList<>();
        for (Specialization s : temp) {
            Specialization.add(specializations, s);
        }
    }

    // EFFECTS: returns the single instance of AvailableSpecializations
    public static AvailableSpecializations getInstance() 
            throws CourseNotFoundException, InvalidInputException, IOException {
        if (singleton == null) {
            singleton = new AvailableSpecializations();
        }
        return singleton;
    }

    // EFFECTS: tries to find specialization with matching abbreviation or name,
    //          throws SpecializationNotFoundException otherwise
    public static Specialization findSpecialization(String str) throws SpecializationNotFoundException {
        for (Specialization s : specializations) {
            if (s.getAbbreviation().compareTo(str) == 0 || s.getName().compareTo(str) == 0) {
                return s;
            }
        }
        throw new SpecializationNotFoundException();
    }

    // REQUIRES: courses is sorted in alphabetical order
    //           first by name then id
    // EFFECTS: returns a list of specializations that can be taken with given courses
    public static List<Specialization> findPossibleSpecializations(List<Course> courses) {
        List<Specialization> out = new ArrayList<>();
        for (Specialization s : specializations) {
            if (s.fulfillsRequirement(courses)) {
                out.add(s);
            }
        }
        return out;
    }

    public static List<Specialization> getSpecializations() {
        return specializations;
    }
}
