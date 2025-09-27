package ui.graphical;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.DefaultListModel;

import model.Course;
import model.UserCourses;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import persistence.JsonReader;
import persistence.JsonWriter;

public class UserCoursesUpdater {
    private static UserCoursesUpdater singleton;

    public static UserCoursesUpdater getInstance() {
        if (singleton == null) {
            singleton = new UserCoursesUpdater();
        }
        return singleton;
    }

    public static void loadUserCourses()
            throws IOException, InvalidInputException, DuplicateCourseException {
        JsonReader reader = new JsonReader("./data/userCourses.json");
        UserCourses.reset();
        for (Course c : reader.readCourses()) {
            UserCourses.addCourse(c);
        }

        reader = new JsonReader("./data/userCoursesUnrelated.json");
        for (Course c : reader.readCourses()) {
            UserCourses.addUnrelatedCourse(c);
        }
    }

    public static void saveUserCourses() throws FileNotFoundException {
        JsonWriter writer = new JsonWriter("./data/userCourses.json");
        writer.open();
        writer.write(UserCourses.getCourses());
        writer.close();

        writer = new JsonWriter("./data/userCoursesUnrelated.json");
        writer.open();
        writer.write(UserCourses.getUnrelatedCourses());
        writer.close();
    }

    public static DefaultListModel<String> getUserCoursesDefaultListModel()
            throws IOException, InvalidInputException, DuplicateCourseException {
        loadUserCourses();

        DefaultListModel<String> out = new DefaultListModel<>();
        for (Course c : UserCourses.getCourses()) {
            out.addElement(c.display(true));
        }
        for (Course c : UserCourses.getUnrelatedCourses()) {
            out.addElement(c.display());
        }

        return out;
    }
}
