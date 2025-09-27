package ui.console;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import model.AvailableCourses;
import model.AvailableSpecializations;
import model.Course;
import model.Specialization;
import model.UserCourses;
import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;
import model.exception.SpecializationNotFoundException;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.EventLogPrinter;
import ui.console.exception.ExitException;

/**
 * Main console app managing interaction of all classes in /model.
 */
public class SpecializationFinderConsole {
    private final String line;
    private final Scanner scanner;

    // MODIFIES: this
    // EFFECTS: initializes class
    public SpecializationFinderConsole() {
        String line = "";
        for (int i = 0; i < 50; i++) {
            line += '-';
        }
        this.line = line;

        scanner = new Scanner(System.in);
    }

    // EFFECTS: runs main event loop
    public void run() 
            throws InvalidInputException, CourseNotFoundException, IOException, DuplicateCourseException {
        AvailableCourses.getInstance();
        AvailableSpecializations.getInstance();
        UserCourses.getInstance();
        
        while (true) {
            printMenu();
            try {
                handleInput();
            } catch (ExitException e) {
                System.out.println("Have a nice day!");
                EventLogPrinter.getInstance();
                EventLogPrinter.printLogs();
                break;
            } catch (InvalidInputException e) {
                System.out.println("Invalid input!");
            }
        }
    }

    // EFFECTS: prints information to console informing user of options
    private void printMenu() {
        System.out.println(line);
        System.out.println("Welcome to the UBC BSc Specialization Explorer!");
        System.out.println("Type \"s\" to save your current course list TO file");
        System.out.println("Type \"l\" to load your current course list FROM file");
        System.out.println("Type \"c\" to view your current course list");
        System.out.println("Type \"n\" to add a course to your course list");
        System.out.println("Type \"r\" to remove a course from your course list");
        System.out.println("Type \"v\" to view specialization requirements");
        System.out.println("Type \"a\" to see what specializations you can apply to");
        System.out.println("Type \"q\" to exit");
        System.out.println();
    }

    // EFFECTS: takes in user input and runs subfunction depending on input
    private void handleInput() 
            throws ExitException, InvalidInputException, IOException, DuplicateCourseException {
        String in = scanner.nextLine().toLowerCase();

        if (checkForCoursePrompt(in)) {
            return;
        }
        if (checkForSpecializationPrompt(in)) {
            return;
        }

        switch (in) {
            case "q":
                throw new ExitException();
            default:
                throw new InvalidInputException();
        }
    }

    // EFFECTS: checks for course related inputs from user,
    //          running appropriate functions as needed.
    //          Returns true if input corresponds with a function
    private boolean checkForCoursePrompt(String input) 
            throws IOException, InvalidInputException, DuplicateCourseException {
        switch (input) {
            case "s":
                saveUserCourses();
                return true;
            case "l":
                loadUserCourses();
                return true;
            case "c":
                displayUserCourses();
                return true;
            case "n":
                addUserCourse();
                return true;
            case "r":
                removeUserCourse();
                return true;
            default:
                return false;
        }
    }

    // EFFECTS: checks for specialization related inputs from user,
    //          running appropriate functions as needed.
    //          Returns true if input corresponds with a function
    private boolean checkForSpecializationPrompt(String input) {
        switch (input) {
            case "v":
                viewSpecializations();
                return true;
            case "a":
                checkPossibleSpecializations();
                return true;
            default:
                return false;
        }
    }

    // EFFECTS: saves current UserCourses.getCourses() iteration to file,
    //          requiring confirmation if user courses is empty
    private void saveUserCourses() throws FileNotFoundException {
        System.out.println(line);
        do {
            if (!UserCourses.getCourses().isEmpty()) {
                break;
            }
            System.out.println("Are you sure you want to save empty user courses to file?\n"
                    + "Type YES (case sensitive) to affirm, or anything else to cancel.");
            String in = scanner.nextLine();
            if (!in.equals("YES")) {
                return;
            }
        } while (false);
        System.out.println("Saving courses...");

        JsonWriter writer = new JsonWriter("./data/userCourses.json");
        writer.open();
        writer.write(UserCourses.getCourses());
        writer.close();

        writer = new JsonWriter("./data/userCoursesUnrelated.json");
        writer.open();
        writer.write(UserCourses.getUnrelatedCourses());
        writer.close();

        System.out.println("Courses saved!");
    }

    // EFFECTS: loads courses from file to UserCourses
    private void loadUserCourses() throws IOException, InvalidInputException, DuplicateCourseException {
        System.out.println(line);
        System.out.println("Loading courses...");

        JsonReader reader = new JsonReader("./data/userCourses.json");
        UserCourses.reset();
        List<Course> courses = reader.readCourses();
        for (Course c : courses) {
            UserCourses.addCourse(c);
        }

        reader = new JsonReader("./data/userCoursesUnrelated.json");
        courses = reader.readCourses();
        for (Course c : courses) {
            UserCourses.addUnrelatedCourse(c);
        }

        System.out.println("Courses loaded!");
    }

    // EFFECTS: displays courses that the user is taking;
    //          if UserCourses is empty returns false,
    //          otherwise returns true
    private boolean displayUserCourses() {
        System.out.println(line);

        System.out.println("SAVED COURSES:");
        if (UserCourses.getCourses().isEmpty() && UserCourses.getUnrelatedCourses().isEmpty()) {
            System.out.println("You don't have any courses at the moment.");
            return false;
        }

        for (Course c : UserCourses.getCourses()) {
            System.out.println(c.display(true));
        }
        for (Course c : UserCourses.getUnrelatedCourses()) {
            System.out.println(c.display(true));
        }
        return true;
    }

    // MODIFIES: UserCourses
    // EFFECTS: prompts user to add Course
    //          giving feedback when necessary
    private void addUserCourse() {
        while (true) {
            System.out.println(line);

            System.out.println("What course would you like to add to your course list?" 
                    + "\n(format as \"CPSC 110\" or \"CPSC110\", or input \"q\" to cancel; case insensitive)");
            String in = scanner.nextLine().toUpperCase().replace(" ", "");

            if (in.equals("Q")) {
                return;
            }

            try {
                UserCourses.addCourse(AvailableCourses.stringToCourse(in));
            } catch (DuplicateCourseException e) {
                System.out.println("That course is already in your course list!");
                continue;
            } catch (InvalidInputException e) {
                System.out.println("Input does not match formatting style!");
                continue;
            } catch (CourseNotFoundException e) {
                addUnrelatedUserCourse(in);
                break;
            }

            break;
        }
    }

    // MODIFIES: UserCourses
    // EFFECTS: creates an unrelated user course unrelated to course requirements to add to user courses
    private void addUnrelatedUserCourse(String courseStr) {
        String name = courseStr.substring(0, 4);
        int id = Integer.valueOf(courseStr.substring(4));
        int credits;
        while (true) {
            System.out.println(courseStr + " course was not found; creating new course. "
                    + "How many credits does this course need?");
            try {
                credits = Integer.valueOf(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
                continue;
            }

            try {
                UserCourses.addUnrelatedCourse(new Course(name, id, credits));
            } catch (InvalidInputException e) {
                System.out.println("Input a positive number!");
                continue;
            }
            break;
        }
    }

    // MODIFIES: UserCourses
    // EFFECTS: first displays the user's courses,
    //          then prompts the user to remove a course
    //          giving feedback when necessary
    private void removeUserCourse() {
        while (true) {
            System.out.println(line);
            if (!displayUserCourses()) {
                return;
            }

            System.out.println("\nWhat course would you like to remove from your course list?" 
                    + "\n(format as \"CPSC 110\" or \"CPSC110\", or input \"q\" to cancel; case insensitive)");
            String in = scanner.nextLine().toUpperCase().replace(" ", "");

            if (in.equals("Q")) {
                return;
            }

            try {
                UserCourses.removeCourse(AvailableCourses.stringToCourse(in));
            } catch (InvalidInputException e) {
                System.out.println("Input does not match formatting style!");
                continue;
            } catch (CourseNotFoundException e) {
                removeUnrelatedUserCourse(in);
                break;
            }
            break;
        }

    }

    // MODIFIES: UserCourses
    // EFFECTS: attempts to remove the given courseStr from
    //          user's unrelated courses
    private void removeUnrelatedUserCourse(String courseStr) {
        String name = courseStr.substring(0, 4);
        int id = Integer.valueOf(courseStr.substring(4));
        try {
            UserCourses.removeUnrelatedCourse(new Course(name, id, 1));
        } catch (CourseNotFoundException e) {
            System.out.println("Invalid course code.");
        } catch (InvalidInputException e) {
            System.out.println("Course does not match formatting style!");
        }
    }

    // EFFECTS: displays all available specializations
    private void viewSpecializations() {
        while (true) {
            System.out.println(line);
            System.out.println("Specializations:");
            for (Specialization s : AvailableSpecializations.getSpecializations()) {
                SpecializationDisplayer.display(s, false);
            }
            
            System.out.println(line);
            System.out.println("What specialization would you like to view the requirements for?"
                    + "\n(type the abbreviation or \"q\" to cancel; case insensitive)");
            String in = scanner.nextLine().toUpperCase();

            if (in.equals("Q")) {
                return;
            }

            try {
                SpecializationDisplayer.display(AvailableSpecializations.findSpecialization(in), true);
            } catch (SpecializationNotFoundException e) {
                System.out.println("That specialization wasn't found!");
                continue;
            }
            waitPrompt();
            break;
        }
    }
    
    // EFFECTS: displays the specializations that the user can apply to
    private void checkPossibleSpecializations() {
        System.out.println(line);
        List<Specialization> canTake = AvailableSpecializations.findPossibleSpecializations(UserCourses.getCourses());

        if (canTake.size() == 0) {
            System.out.println("You currently aren't able to apply to any specializations;"
                    + "\ntry adding more courses!");
            waitPrompt();
            return;
        }

        System.out.println("Here are the specializations you can apply to:");
        for (Specialization s : canTake) {
            SpecializationDisplayer.display(s, false);
        }
        waitPrompt();
    }

    // EFFECTS: waits for user to input anything before exiting method
    private void waitPrompt() {
        System.out.print("(enter anything to continue)");
        scanner.nextLine();
    }
}
