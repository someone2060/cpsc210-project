package ui.graphical;

import java.awt.*;
import java.io.IOException;

import javax.swing.*;

import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import ui.graphical.listener.*;

public class CoursePanel extends JPanel {
    private JList<String> list;
    private JTextField courseName;
    
    private final String addString = "Add course";
    private final String removeString = "Remove course";

    public CoursePanel(Font font, int visibleRowCount)
            throws IOException, InvalidInputException, DuplicateCourseException {
        ScreenResolution.getInstance();

        createCourseList(font, visibleRowCount);
        createButtons();
    }

    private void createCourseList(Font font, int visibleRowCount) 
            throws IOException, InvalidInputException, DuplicateCourseException {
        UserCoursesUpdater.getInstance();
        DefaultListModel<String> listModel = UserCoursesUpdater.getUserCoursesDefaultListModel();
        list = new JList<>(listModel);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedIndex(0);
        CourseSelectionListener.getInstance();
        CourseSelectionListener.setList(list);
        list.setFont(font);
        list.setVisibleRowCount(visibleRowCount);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setPreferredSize(
            new Dimension(ScreenResolution.getWidth() / 6, ScreenResolution.getHeight()));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtons() {
        JButton addButton = new JButton(addString);
        addButton.setActionCommand(addString);
        addButton.setEnabled(false);
        AddCourseListener.getInstance();
        AddCourseListener.setButton(addButton);

        JButton removeButton = new JButton(removeString);
        removeButton.setActionCommand(removeString);
        RemoveCourseListener.getInstance();
        RemoveCourseListener.setButton(removeButton);

        courseName = new JTextField(10);
        CourseNameListener.getInstance();
        CourseNameListener.setTextField(courseName);

        //Create a panel that uses BoxLayout.
        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane,
                                           BoxLayout.LINE_AXIS));
        buttonPane.add(removeButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(courseName);
        buttonPane.add(addButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        add(buttonPane, BorderLayout.PAGE_END);
    }
}