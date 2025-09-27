package ui.graphical;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import ui.graphical.listener.SpecializationSelectionListener;
import ui.graphical.listener.ViewSpecializationListener;

public class SpecializationPanel extends JPanel {
    private JList<String> list;
    private final String updateString = "Update available specializations";
    private final String viewString = "View selected specialization";

    public SpecializationPanel(Font font, int visibleRowCount)
            throws CourseNotFoundException, InvalidInputException, IOException {
        ScreenResolution.getInstance();
        SpecializationUpdater.getInstance();

        createSpecializationList(font, visibleRowCount);
        createButtons();
    }

    private void createSpecializationList(Font font, int visibleRowCount) 
            throws CourseNotFoundException, InvalidInputException, IOException {
        DefaultListModel<String> listModel = SpecializationUpdater.getSpecializationsDefaultListModel();
        list = new JList<>(listModel);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedIndex(0);
        SpecializationSelectionListener.getInstance();
        SpecializationSelectionListener.setList(list);
        list.setFont(font);
        list.setVisibleRowCount(visibleRowCount);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setPreferredSize(
            new Dimension(ScreenResolution.getWidth() * 5 / 6, ScreenResolution.getHeight()));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtons() {
        JButton updateButton = new JButton(updateString);
        updateButton.setActionCommand(updateString);
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    list.setModel(SpecializationUpdater.getSpecializationsDefaultListModel());
                } catch (CourseNotFoundException | InvalidInputException | IOException e1) {
                    e1.printStackTrace();
                }
            }
        });

        JButton viewButton = new JButton(viewString);
        viewButton.setActionCommand(viewString);
        ViewSpecializationListener.getInstance();
        ViewSpecializationListener.setButton(viewButton);
        
        //Create a panel that uses BoxLayout.
        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane,
                                           BoxLayout.LINE_AXIS));
        buttonPane.add(updateButton);
        buttonPane.add(viewButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        add(buttonPane, BorderLayout.PAGE_END);
    }
}
