package ui.graphical.listener;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;

import model.AvailableCourses;
import model.Course;
import model.UserCourses;
import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import ui.graphical.UserCoursesUpdater;

public class AddCourseListener implements ActionListener {
    private static AddCourseListener singleton;

    private static JButton button;

    public static AddCourseListener getInstance() {
        if (singleton == null) {
            singleton = new AddCourseListener();
        }
        return singleton;
    }

    public static void setButton(JButton button) {
        if (AddCourseListener.button != button) {
            AddCourseListener.button = button;
            button.addActionListener(singleton);
            setEnabled(false);
        }
    }

    public static void setEnabled(boolean enabled) {
        button.setEnabled(enabled);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String courseStr = CourseNameListener.getText().toUpperCase().replace(" ", "");

        try {
            AvailableCourses.getInstance();
        } catch (InvalidInputException | IOException e1) {
            e1.printStackTrace();
        }

        try {
            UserCourses.addCourse(AvailableCourses.stringToCourse(courseStr));
        } catch (DuplicateCourseException | InvalidInputException e1) {
            Toolkit.getDefaultToolkit().beep();
            CourseNameListener.highlightText();
            return;
        } catch (CourseNotFoundException e1) {
            addUnrelatedCourse(courseStr);
        }

        try {
            UserCoursesUpdater.saveUserCourses();
            CourseNameListener.resetText();
            CourseSelectionListener.update();
        } catch (IOException | InvalidInputException | DuplicateCourseException e1) {
            e1.printStackTrace();
        }
    }

    private void addUnrelatedCourse(String courseStr) {
        String name = courseStr.substring(0, 4);
        int id = Integer.valueOf(courseStr.substring(4));
        try {
            UserCourses.addUnrelatedCourse(new Course(name, id, 1));
        } catch (InvalidInputException e) {
            e.printStackTrace();
        }
    }
}
