package ui.console;

import model.Course;
import model.CourseRequirement;
import model.Specialization;
import model.CourseRequirement.Connective;

/**
 * Helper class displaying a specialization in console readable format.
 */
public class SpecializationDisplayer {
    private static SpecializationDisplayer singleton;

    private static final int numSpaces = 2;

    // EFFECTS: initializes this class
    private SpecializationDisplayer() {
    }

    // EFFECTS: returns the single instance of AvailableSpecializations
    public static SpecializationDisplayer getInstance() {
        if (singleton == null) {
            singleton = new SpecializationDisplayer();
        }
        return singleton;
    }

    // EFFECTS: prints the Specialization in String readable format
    public static void display(Specialization specialization, boolean showRequirements) {
        if (!showRequirements) {
            System.out.printf("%s (%s)\n", specialization.getName(), specialization.getAbbreviation());
            return;
        }
        System.out.printf("%s (%s) requirements:\n", specialization.getName(), specialization.getAbbreviation());
        display(specialization);
    }

    // EFFECTS: prints the CourseRequirement in String readable format
    private static void display(CourseRequirement courseReq) {
        for (int i = 0; i < courseReq.getCourses().size(); i++) {
            Course c = courseReq.getCourses().get(i);

            System.out.print(c.display());
            if (i == courseReq.getCourses().size() - 1 && courseReq.getCourseRequirements().isEmpty()) {
                System.out.println();
                break;
            }
            displayConnective(courseReq.getConnective());
        }
        for (int i = 0; i < courseReq.getCourseRequirements().size(); i++) {
            CourseRequirement cr = courseReq.getCourseRequirements().get(i);

            display(cr, numSpaces);
            if (i == courseReq.getCourseRequirements().size() - 1) {
                break;
            }
            displayConnective(courseReq.getConnective());
        }
    }

    // EFFECTS: prints the CourseRequirement in String readable format,
    //          with the added number of spaces before each line
    private static void display(CourseRequirement courseReq, int spaces) {
        String spacesStr = "";
        for (int i = 0; i < spaces; i++) {
            spacesStr += " ";
        }
        for (int i = 0; i < courseReq.getCourses().size(); i++) {
            Course c = courseReq.getCourses().get(i);

            System.out.print(spacesStr);
            System.out.print(c.display());
            if (i == courseReq.getCourses().size() - 1 && courseReq.getCourseRequirements().isEmpty()) {
                System.out.println();
                break;
            }
            displayConnective(courseReq.getConnective());
        }
        for (int i = 0; i < courseReq.getCourseRequirements().size(); i++) {
            CourseRequirement cr = courseReq.getCourseRequirements().get(i);

            display(cr, spaces + numSpaces);
            if (i == courseReq.getCourseRequirements().size() - 1) {
                break;
            }
            System.out.print(spacesStr);
            displayConnective(courseReq.getConnective());
        }
    }

    // EFFECTS: prints " or" or " and" based on connective
    private static void displayConnective(Connective connective) {
        if (connective == Connective.AND) {
            System.out.println(" and");
            return;
        }
        System.out.println(" or");
    }
}
