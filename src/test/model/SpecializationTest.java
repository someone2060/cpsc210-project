package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.CourseRequirement.Connective;
import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;

public class SpecializationTest {
    Specialization specializationPhysics;
    Specialization specializationCompSci;
    Specialization specializationMath;

    List<Course> courses;
    List<Specialization> specializations;

    @BeforeEach
    void runBefore() throws InvalidInputException, CourseNotFoundException, IOException {
        AvailableCourses.getInstance();

        courses = new ArrayList<>();
        specializations = new ArrayList<>();

        specializationPhysics = new Specialization("Physics", "PHYS",
                new CourseRequirementBuilder(Connective.AND)
                        .addCourseRequirement(new CourseRequirement(new CourseRequirementBuilder(Connective.OR)
                                .addCourse(AvailableCourses.findCourse("MATH", 101))
                                .addCourse(AvailableCourses.findCourse("MATH", 121))))
                        .addCourseRequirement(new CourseRequirement(new CourseRequirementBuilder(Connective.OR)
                                .addCourse(AvailableCourses.findCourse("PHYS", 108))
                                .addCourseRequirement(new CourseRequirement(new CourseRequirementBuilder(Connective.AND)
                                        .addCourse(AvailableCourses.findCourse("PHYS", 118))
                                        .addCourse(AvailableCourses.findCourse("PHYS", 119))))
                                .addCourseRequirement(new CourseRequirement(new CourseRequirementBuilder(Connective.AND)
                                        .addCourse(AvailableCourses.findCourse("PHYS", 158))
                                        .addCourse(AvailableCourses.findCourse("PHYS", 159)))))));

        specializationMath = new Specialization("Mathematics", "MATH",
                new CourseRequirementBuilder(Connective.OR)
                        .addCourse(AvailableCourses.findCourse("MATH", 101))
                        .addCourse(AvailableCourses.findCourse("MATH", 121)));

        specializationCompSci = new Specialization("Computer Science", "CPSC",
                new CourseRequirementBuilder(Connective.OR)
                        .addCourse(AvailableCourses.findCourse("CPSC", 110))
                        .addCourse(AvailableCourses.findCourse("CPSC", 107)));
    }

    @Test
    void constructorTest() throws CourseNotFoundException {
        assertEquals("Computer Science", specializationCompSci.getName());
        assertEquals("CPSC", specializationCompSci.getAbbreviation());

        assertEquals(Connective.OR, specializationCompSci.getConnective());
        assertTrue(specializationCompSci.getCourseRequirements().isEmpty());

        assertEquals(2, specializationCompSci.getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 107), specializationCompSci.getCourses().get(0));
        assertEquals(AvailableCourses.findCourse("CPSC", 110), specializationCompSci.getCourses().get(1));
    }

    @Test
    void fulfillsRequirementTest() throws CourseNotFoundException {
        assertFalse(specializationPhysics.fulfillsRequirement(courses));

        Course.add(courses, AvailableCourses.findCourse("MATH", 101));
        assertFalse(specializationPhysics.fulfillsRequirement(courses));

        Course.add(courses, AvailableCourses.findCourse("PHYS", 108));
        assertTrue(specializationPhysics.fulfillsRequirement(courses));

        Course.add(courses, AvailableCourses.findCourse("PHYS", 118));
        courses.remove(AvailableCourses.findCourse("PHYS", 108));
        assertFalse(specializationPhysics.fulfillsRequirement(courses));

        Course.add(courses, AvailableCourses.findCourse("PHYS", 119));
        assertTrue(specializationPhysics.fulfillsRequirement(courses));

        courses.remove(AvailableCourses.findCourse("PHYS", 119));
        Course.add(courses, AvailableCourses.findCourse("PHYS", 159));
        assertFalse(specializationPhysics.fulfillsRequirement(courses));

        Course.add(courses, AvailableCourses.findCourse("PHYS", 158));
        assertTrue(specializationPhysics.fulfillsRequirement(courses));

        courses.remove(AvailableCourses.findCourse("MATH", 101));
        assertFalse(specializationPhysics.fulfillsRequirement(courses));
    }

    @Test
    public void addTest() {
        Specialization.add(specializations, specializationPhysics);
        assertEquals(1, specializations.size());
        assertEquals(specializationPhysics, specializations.get(0));

        Specialization.add(specializations, specializationCompSci);
        assertEquals(2, specializations.size());
        assertEquals(specializationCompSci, specializations.get(0));
        assertEquals(specializationPhysics, specializations.get(1));

        Specialization.add(specializations, specializationMath);
        assertEquals(3, specializations.size());
        assertEquals(specializationCompSci, specializations.get(0));
        assertEquals(specializationMath, specializations.get(1));
        assertEquals(specializationPhysics, specializations.get(2));
    }
}
