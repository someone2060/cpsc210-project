package ui.graphical;

import javax.swing.JFrame;

import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import ui.graphical.listener.WindowCloseListener;

import java.io.IOException;

public class SpecializationFinderFrame extends JFrame {

    // MODIFIES: this
    // EFFECTS: initializes main GUI JFrame
    public SpecializationFinderFrame() 
            throws CourseNotFoundException, InvalidInputException, IOException, DuplicateCourseException {
        super("Specialization Finder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ParentPanel newContentPane = new ParentPanel();
        newContentPane.setOpaque(true); //content panes must be opaque
        add(newContentPane);

        pack();

        addWindowListener(WindowCloseListener.getInstance());
    }

    // EFFECTS: displays the JFrame and starts associated processes
    public void display() {
        setVisible(true);
    }
}
