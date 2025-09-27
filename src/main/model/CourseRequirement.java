package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages a course requirement consisting of a propositional logic connective (and/or),
 * and the course(s) and course requirement(s) needed to satisfy the logical connective.
 */
public class CourseRequirement {

    // type of connective in propositional logic
    public enum Connective {
        AND,
        OR
    }

    private final Connective connective;
    private final List<Course> courses;
    private final List<CourseRequirement> courseRequirements;

    // MODIFIES: this
    // EFFECTS: initializes class with courses and course requirements
    //          from CourseRequirementBuilder
    public CourseRequirement(CourseRequirementBuilder courseRequirementBuilder) {
        connective = courseRequirementBuilder.getConnective();
        courses = new ArrayList<>();
        courseRequirements = new ArrayList<>();

        for (Course c : courseRequirementBuilder.getCourses()) {
            Course.add(courses, c);
        }
        for (CourseRequirement cr : courseRequirementBuilder.getCourseRequirements()) {
            courseRequirements.add(cr);
        }
    }

    // REQUIRES: courses is sorted in alphabetical order,
    //           first by name then id
    // EFFECTS: checks if the list of given courses fulfill the list
    //          of requirements with the appropriate connective
    public boolean fulfillsRequirement(List<Course> courses) {
        if (connective == Connective.OR) {
            return fulfillsOr(courses);
        }
        return fulfillsAnd(courses);
    }

    // REQURIES: courses is sorted in alphabetical order,
    //           first by name then id
    // EFFECTS: if all courses AND course requirements are fulfilled, 
    //          returns true; returns false otherwise
    private boolean fulfillsAnd(List<Course> courses) {
        for (Course c : this.courses) {
            if (!courses.contains(c)) {
                return false;
            }
        }

        for (CourseRequirement cr : courseRequirements) {
            if (!cr.fulfillsRequirement(courses)) {
                return false;
            }
        }
        return true;
    }

    // REQURIES: courses is sorted in alphabetical order,
    //           first by name then id
    // EFFECTS: if any course OR course requirement is fulfilled, 
    //          returns true; returns false otherwise
    private boolean fulfillsOr(List<Course> courses) {
        for (Course c : this.courses) {
            if (courses.contains(c)) {
                return true;
            }
        }

        for (CourseRequirement cr : courseRequirements) {
            if (cr.fulfillsRequirement(courses)) {
                return true;
            }
        }
        return false;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<CourseRequirement> getCourseRequirements() {
        return courseRequirements;
    }
    
    public Connective getConnective() {
        return connective;
    }
}
