package ui.graphical.listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;

import model.UserCourses;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import ui.graphical.UserCoursesUpdater;

public class RemoveCourseListener implements ActionListener {
    private static RemoveCourseListener singleton;

    private static JButton button;

    public static RemoveCourseListener getInstance() {
        if (singleton == null) {
            singleton = new RemoveCourseListener();
        }
        return singleton;
    }

    public static void setButton(JButton button) {
        if (RemoveCourseListener.button != button) {
            RemoveCourseListener.button = button;
            button.addActionListener(singleton);
            setEnabled(true);
        }
    }

    public static void setEnabled(boolean enabled) {
        button.setEnabled(enabled);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int index = CourseSelectionListener.getSelectedIndex();

        if (index >= UserCourses.getCourses().size()) {
            UserCourses.removeUnrelatedCourse(index - UserCourses.getCourses().size());
        } else {
            UserCourses.removeCourse(index);
        }

        if (UserCourses.getCourses().size() == 0) {
            RemoveCourseListener.setEnabled(false);
        }

        try {
            UserCoursesUpdater.saveUserCourses();
            CourseSelectionListener.update();
        } catch (IOException | InvalidInputException | DuplicateCourseException e1) {
            e1.printStackTrace();
        }

    }
}
