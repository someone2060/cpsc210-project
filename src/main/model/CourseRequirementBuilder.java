package model;

import java.util.ArrayList;
import java.util.List;

import model.CourseRequirement.Connective;

/**
 * Helper class using builder design pattern to easily construct a CourseRequirement class.
 * After initializing a CourseRequirementBuilder, use the corresponding .add[x]() methods
 * as desired.
 */
public class CourseRequirementBuilder {
    private final ArrayList<Course> courses;
    private final ArrayList<CourseRequirement> courseRequirements;
    private final Connective connective;

    // MODIFIES: this
    // EFFECTS: initializes class with
    //          empty list of courses and
    //          course requirements
    public CourseRequirementBuilder(Connective connective) {
        this.connective = connective;
        courses = new ArrayList<>();
        courseRequirements = new ArrayList<>();
    }
    
    // MODIFIES: this
    // EFFECTS: returns the same object, but with the given
    //          course added to CourseRequirementBuilder
    public CourseRequirementBuilder addCourse(Course course) {
        Course.add(courses, course);
        EventLog.getInstance().logEvent(new Event(String.format("Added %s to course builder", course.display())));
        return this;
    }
    
    // MODIFIES: this
    // EFFECTS: returns the same object, but with the given
    //          course requirement added to CourseRequirementBuilder
    public CourseRequirementBuilder addCourseRequirement(CourseRequirement courseRequirement) {
        courseRequirements.add(courseRequirement);
        EventLog.getInstance().logEvent(new Event("Added course requirement to course builder"));
        return this;
    }

    public Connective getConnective() {
        return connective;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<CourseRequirement> getCourseRequirements() {
        return courseRequirements;
    }
}
