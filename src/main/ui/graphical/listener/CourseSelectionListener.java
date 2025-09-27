package ui.graphical.listener;

import java.io.IOException;

import javax.swing.JList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import ui.graphical.UserCoursesUpdater;

public class CourseSelectionListener implements ListSelectionListener {
    private static CourseSelectionListener singleton;
    private static JList<String> list;

    public static CourseSelectionListener getInstance() {
        if (singleton == null) {
            singleton = new CourseSelectionListener();
        }
        return singleton;
    }

    public static void setList(JList<String> list) {
        if (CourseSelectionListener.list != list) {
            CourseSelectionListener.list = list;
            list.addListSelectionListener(singleton);
        }
    }

    public static void update() throws IOException, InvalidInputException, DuplicateCourseException {
        list.setModel(UserCoursesUpdater.getUserCoursesDefaultListModel());
        list.setSelectedIndex(-1);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {

            if (list.getSelectedIndex() == -1) {
            //No selection, disable remove button.
                RemoveCourseListener.setEnabled(false);

            } else {
            //Selection, enable the remove button.
                RemoveCourseListener.setEnabled(true);
            }
        }
    }

    public static int getSelectedIndex() {
        return list.getSelectedIndex();
    }
}
