package ui.graphical;

import java.io.IOException;
import java.util.List;

import javax.swing.DefaultListModel;

import model.AvailableSpecializations;
import model.Specialization;
import model.UserCourses;
import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;

public class SpecializationUpdater {
    private static SpecializationUpdater singleton;

    public static SpecializationUpdater getInstance() {
        if (singleton == null) {
            singleton = new SpecializationUpdater();
        }
        return singleton;
    }

    public static DefaultListModel<String> getSpecializationsDefaultListModel() 
            throws CourseNotFoundException, InvalidInputException, IOException {
        AvailableSpecializations.getInstance();
        List<Specialization> specializations = AvailableSpecializations
                .findPossibleSpecializations(UserCourses.getCourses());
        DefaultListModel<String> out = new DefaultListModel<>();
        for (Specialization s : specializations) {
            out.addElement(s.getName());
        }
        return out;
    }
}
