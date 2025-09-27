package ui.graphical.listener;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import ui.EventLogPrinter;

public class WindowCloseListener implements WindowListener {
    private static WindowCloseListener singleton;

    public static WindowCloseListener getInstance() {
        if (singleton == null) {
            singleton = new WindowCloseListener();
        }
        return singleton;
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowClosing(WindowEvent e) {
        EventLogPrinter.getInstance();
        EventLogPrinter.printLogs();
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowOpened(WindowEvent e) {
    }
    
}
