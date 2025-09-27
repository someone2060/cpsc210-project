package model;

import java.util.List;

/**
 * Manages a specialization containing its name and course requirement.
 * Extends CourseRequirement, varying by having a name and abbreviation.
 */
public class Specialization extends CourseRequirement {
    private final String name;
    private final String abbreviation;

    // MODIFIES: this
    // EFFECTS: initializes specialization with given
    //          name, abbreviation, and courseRequirementBuilder
    public Specialization(String name, String abbreviation, CourseRequirementBuilder courseRequirementBuilder) {
        super(courseRequirementBuilder);
        this.name = name;
        this.abbreviation = abbreviation;
    }

    // REQUIRES: list is sorted alphabetically by name
    // MODIFIES: list
    // EFFECTS: alphabetically adds specialization s
    //          into list by name
    public static void add(List<Specialization> list, Specialization s) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getAbbreviation().compareTo(s.getAbbreviation()) > 0) {
                list.add(i, s);
                EventLog.getInstance().logEvent(new Event(
                        String.format("Alphabetically added %s to a list of specializations at index %d", 
                                s.getName(), i)));
                return;
            }
        }
        EventLog.getInstance().logEvent(new Event(
                String.format("Alphabetically added %s to a list of specializations at end", s.getName())));
        list.add(s);
    }

    public String getName() {
        return name;
    }

    public String getAbbreviation() {
        return abbreviation;
    }
}
