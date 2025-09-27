package model;

import java.util.List;
import java.util.Objects;

import org.json.JSONObject;

import model.exception.InvalidInputException;
import persistence.Writable;

/**
 * Class that manages a course and all associated data.
 * Includes static method .add() which is used in place of the standard List method.
 */
public class Course implements Writable {
    private final String name;
    private final int id;
    private final int credits;

    // MODIFIES: this
    // EFFECTS: if name isn't 4 letters long, or
    //          id isn't a 3 digit number, or
    //          credits isn't positive,
    //          throws InvalidInputException;
    //          otherwise, initializes Course with 
    //          given class, id, and credits
    public Course(String name, int id, int credits) throws InvalidInputException {
        if (name.length() != 4) {
            throw new InvalidInputException();
        }
        
        if (id < 100 || id >= 1000) {
            throw new InvalidInputException();
        }
        
        if (credits <= 0) {
            throw new InvalidInputException();
        }

        this.name = name;
        this.id = id;
        this.credits = credits;
    }

    // EFFECTS: combines data in class into readable String,
    //          excluding credit display
    public String display() {
        return String.format("%s %d", name, id);
    }

    // EFFECTS: combines data in class into readable String,
    //          displaying credits if displayCredits == true
    public String display(boolean displayCredits) {
        if (!displayCredits) {
            return display();
        }

        return String.format("%s (%d)", display(), credits);
    }

    // EFFECTS: compares alphabetical order of this against course
    //          first by name then id; returns -1 if this.course < course,
    //                                 returns  0 if this.course = course,
    //                                 returns  1 if this.course > course
    public int compareTo(Course course) {
        if (this.equals(course)) {
            return 0;
        }

        int out = name.compareTo(course.getName());

        if (out != 0) {
            return (out < 0) ? -1 : 1;
        }

        return (id < course.getId()) ? -1 : 1;
    }

    // REQUIRES: list is sorted alphabetically
    //           first by name then id
    // MODIFIES: list
    // EFFECTS: alphabetically adds course c into list
    //          first by name then id
    public static void add(List<Course> list, Course c) {
        for (int i = 0; i < list.size(); i++) {
            int result = c.compareTo(list.get(i));
            if (result > 0) {
                continue;
            }

            EventLog.getInstance().logEvent(new Event(String.format(
                    "Alphabetically added %s to a course list at index %d", c.display(), i)));
            list.add(i, c);
            return;
        }
        EventLog.getInstance().logEvent(new Event(String.format("Alphabetically added %s to a course list at the end", 
                c.display())));
        list.add(c);

    }

    @Override
    public JSONObject toJson() {
        JSONObject out = new JSONObject();
        out.accumulate("name", name);
        out.accumulate("id", id);
        out.accumulate("credits", credits);
        return out;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Course other = (Course) obj;
        if (!name.equals(other.name)) {
            return false;
        }
        if (id != other.id) {
            return false;
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getCredits() {
        return credits;
    }
}