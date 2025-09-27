package ui.graphical.listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

import model.AvailableSpecializations;
import model.Specialization;
import model.exception.SpecializationNotFoundException;
import ui.graphical.SpecializationInfoFrame;

public class ViewSpecializationListener implements ActionListener {
    private static ViewSpecializationListener singleton;

    private static JButton button;

    public static ViewSpecializationListener getInstance() {
        if (singleton == null) {
            singleton = new ViewSpecializationListener();
        }
        return singleton;
    }

    public static void setButton(JButton button) {
        if (ViewSpecializationListener.button != button) {
            ViewSpecializationListener.button = button;
            button.addActionListener(singleton);
            setEnabled(true);
        }
    }

    public static void setEnabled(boolean enabled) {
        button.setEnabled(enabled);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = SpecializationSelectionListener.getSelectedValue();

        Specialization specialization;
        try {
            specialization = AvailableSpecializations.findSpecialization(name);
        } catch (SpecializationNotFoundException e1) {
            specialization = new Specialization("there's a bug", "figure out what's going on?", null);
            e1.printStackTrace();
        }

        JFrame frame = new SpecializationInfoFrame(specialization);
        frame.pack();
        frame.setVisible(true);
    }
}
