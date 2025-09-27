package ui.graphical;

import java.awt.*;
import java.io.IOException;

import javax.swing.*;

import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;

/**
 * Manages main panel displaying everything
 */
public class ParentPanel extends JPanel {
    private final int visibleRowCount = 10;

    public ParentPanel()
            throws CourseNotFoundException, InvalidInputException, IOException, DuplicateCourseException {

        Font fontBold = new Font("Monospaced", Font.BOLD, 18);
        Font font = new Font("Monospaced", Font.PLAIN, 18);

        CoursePanel coursePanel = new CoursePanel(fontBold, visibleRowCount);
        SpecializationPanel specializationPanel = new SpecializationPanel(font, visibleRowCount);

        add(coursePanel, BorderLayout.LINE_START);
        add(specializationPanel, BorderLayout.LINE_END);
    }
}
