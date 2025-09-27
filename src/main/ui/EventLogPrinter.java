package ui;

import model.Event;
import model.EventLog;

public class EventLogPrinter {
    private static EventLogPrinter singleton;

    public static EventLogPrinter getInstance() {
        if (singleton == null) {
            singleton = new EventLogPrinter();
        }
        return singleton;
    }

    public static void printLogs() {
        for (Event e : EventLog.getInstance()) {
            System.out.println(e.getDate() + ": " + e.getDescription());
        }
    }
}
