package model;

import java.util.ArrayList;
import java.util.List;

import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;

/**
 * A singleton storing the user's courses.
 * Has own add/remove methods specific to UserCourses.
 */
public class UserCourses {

    private static UserCourses singleton;
    private static List<Course> courses;
    private static List<Course> unrelatedCourses;
    
    // EFFECTS: initializes UserCourses with
    //          empty list of courses and unrelatedCourses
    private UserCourses() {
        reset();
    }

    // EFFECTS: returns the single instance of UserCourses
    public static UserCourses getInstance() {
        if (singleton == null) {
            singleton = new UserCourses();
        }
        return singleton;
    }

    // MODIFIES: this
    // EFFECTS: if Course c is already in courses
    //          throws DuplicateCourseException,
    //          otherwise adds c alphabetically into courses
    public static void addCourse(Course c) throws DuplicateCourseException {
        if (courses.contains(c)) {
            throw new DuplicateCourseException();
        }

        EventLog.getInstance().logEvent(new Event(
                String.format("Alphabetically added %s to UserCourses.courses", c.display())));
        Course.add(courses, c);
    }

    // MODIFIES: this
    // EFFECTS: if c isn't stored in list of courses
    //          throws CourseNotFoundException,
    //          otherwise removes given course
    //          from list of courses
    public static void removeCourse(Course c) throws CourseNotFoundException {
        EventLog.getInstance().logEvent(new Event(
                String.format("Attempted to remove %s from UserCourses.courses", c.display())));
        if (!courses.remove(c)) {
            throw new CourseNotFoundException();
        }
    }

    // MODIFIES: this
    // EFFECTS: removes course at index i
    //          from list of courses
    public static void removeCourse(int i) {
        EventLog.getInstance().logEvent(new Event(
                String.format("Removed course at index %d from UserCourses.courses", i)));
        courses.remove(i);
    }

    // MODIFIES: this
    // EFFECTS: adds c alphabetically into unrelated courses
    public static void addUnrelatedCourse(Course c) {
        EventLog.getInstance().logEvent(new Event(
                String.format("Alphabetically added %s to UserCourses.unrelatedCourses", c.display())));
        Course.add(unrelatedCourses, c);
    }

    // MODIFIES: this
    // EFFECTS: if c isn't stored in list of unrelated courses
    //          throws CourseNotFoundException,
    //          otherwise removes given course
    //          from list of unrelated courses
    public static void removeUnrelatedCourse(Course c) throws CourseNotFoundException {
        EventLog.getInstance().logEvent(new Event(
                String.format("Attempted to remove %s from UserCourses.unrelatedCourses", c.display())));
        for (int i = 0; i < unrelatedCourses.size(); i++) {
            Course course = unrelatedCourses.get(i);
            if (!course.equals(c)) {
                continue;
            }
            
            unrelatedCourses.remove(i);
            return;
        }
        throw new CourseNotFoundException();
    }

    // MODIFIES: this
    // EFFECTS: removes unrelated course at index i
    //          from list of unrelated courses
    public static void removeUnrelatedCourse(int i) {
        EventLog.getInstance().logEvent(new Event(
                String.format("Removed unrelated course at index %d from UserCourses.unrelatedCourses", i)));
        unrelatedCourses.remove(i);
    }

    // MODIFIES: this
    // EFFECTS: resets courses to be empty
    public static void reset() {
        EventLog.getInstance().logEvent(
            new Event("Set UserCourses.courses and UserCourses.unrelatedCourses to empty"));
        courses = new ArrayList<>();
        unrelatedCourses = new ArrayList<>();
    }

    public static List<Course> getCourses() {
        return courses;
    }

    public static List<Course> getUnrelatedCourses() {
        return unrelatedCourses;
    }
}
