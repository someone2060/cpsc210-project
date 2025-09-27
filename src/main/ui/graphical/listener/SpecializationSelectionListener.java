package ui.graphical.listener;

import java.io.IOException;

import javax.swing.JList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import ui.graphical.SpecializationUpdater;

public class SpecializationSelectionListener implements ListSelectionListener {
    private static SpecializationSelectionListener singleton;
    private static JList<String> list;

    public static SpecializationSelectionListener getInstance() {
        if (singleton == null) {
            singleton = new SpecializationSelectionListener();
        }
        return singleton;
    }

    public static void setList(JList<String> list) {
        if (SpecializationSelectionListener.list != list) {
            SpecializationSelectionListener.list = list;
            list.addListSelectionListener(singleton);
        }
    }

    public static void update() 
            throws CourseNotFoundException, InvalidInputException, IOException {
        list.setModel(SpecializationUpdater.getSpecializationsDefaultListModel());
        list.setSelectedIndex(-1);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {

            if (list.getSelectedIndex() == -1) {
            //No selection, disable view button.
                ViewSpecializationListener.setEnabled(false);

            } else {
            //Selection, enable the view button.
                ViewSpecializationListener.setEnabled(true);
            }
        }
    }

    public static String getSelectedValue() {
        return list.getSelectedValue();
    }
}
