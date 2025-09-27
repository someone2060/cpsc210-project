package ui.graphical.listener;

import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class CourseNameListener implements DocumentListener {

    private static CourseNameListener singleton;
    private static JTextField textField;

    public static void setTextField(JTextField textField) {
        if (CourseNameListener.textField != textField) {
            CourseNameListener.textField = textField;
            textField.getDocument().addDocumentListener(singleton);
        }
    }

    public static CourseNameListener getInstance() {
        if (singleton == null) {
            singleton = new CourseNameListener();
        }
        return singleton;
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        if (!handleEmptyTextField(e)) {
            AddCourseListener.setEnabled(true);
        }
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        AddCourseListener.setEnabled(true);
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        handleEmptyTextField(e);
    }

    private boolean handleEmptyTextField(DocumentEvent e) {
        if (e.getDocument().getLength() <= 0) {
            AddCourseListener.setEnabled(false);
            return true;
        }
        return false;
    }

    public static String getText() {
        return textField.getText();
    }
    
    public static void highlightText() {
        textField.requestFocusInWindow();
        textField.selectAll();
    }
    
    public static void resetText() {
        textField.requestFocusInWindow();
        textField.setText("");
    }
}
