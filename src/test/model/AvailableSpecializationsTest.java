package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import model.exception.SpecializationNotFoundException;

public class AvailableSpecializationsTest {
    List<Course> courses;

    @BeforeEach
    void runBefore() throws InvalidInputException, CourseNotFoundException, IOException {
        AvailableCourses.getInstance();
        AvailableSpecializations.getInstance();

        courses = new ArrayList<>();
    }

    @Test
    void getInstanceTest() throws InvalidInputException, CourseNotFoundException, IOException {
        assertEquals(AvailableSpecializations.getInstance(), AvailableSpecializations.getInstance());
    }

    @Test
    void findCourseTest() throws SpecializationNotFoundException, CourseNotFoundException {
        assertEquals("Computer Science", AvailableSpecializations.findSpecialization("CPSC").getName());
        assertEquals("CPSC", AvailableSpecializations.findSpecialization("CPSC").getAbbreviation());
        assertEquals(2, AvailableSpecializations.findSpecialization("CPSC").getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 107),
                AvailableSpecializations.findSpecialization("CPSC").getCourses().get(0));
        assertEquals(AvailableCourses.findCourse("CPSC", 110),
                AvailableSpecializations.findSpecialization("CPSC").getCourses().get(1));
        assertTrue(AvailableSpecializations.findSpecialization("CPSC")
                .getCourseRequirements().isEmpty());

        assertThrowsExactly(SpecializationNotFoundException.class,
                () -> AvailableSpecializations.findSpecialization("LOL"));
        assertThrowsExactly(SpecializationNotFoundException.class,
                () -> AvailableSpecializations.findSpecialization("LMAO"));
    }

    @Test
    void findPossibleSpecializationsTest() throws SpecializationNotFoundException, CourseNotFoundException {
        assertTrue(AvailableSpecializations.findPossibleSpecializations(courses).isEmpty());

        Course.add(courses, AvailableCourses.findCourse("CPSC", 107));
        assertEquals(2, AvailableSpecializations.findPossibleSpecializations(courses).size());
        assertEquals(AvailableSpecializations.findSpecialization("Computer Science"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(0));
        assertEquals(AvailableSpecializations.findSpecialization("Computational Intelligence and Design"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(1));

        Course.add(courses, AvailableCourses.findCourse("MATH", 101));
        assertEquals(6, AvailableSpecializations.findPossibleSpecializations(courses).size());
        assertEquals(AvailableSpecializations.findSpecialization("CPSC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(0));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC, MATH"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(1));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC, STAT"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(2));
        assertEquals(AvailableSpecializations.findSpecialization("Computational Intelligence and Design"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(3));
        assertEquals(AvailableSpecializations.findSpecialization("MASC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(4));
        assertEquals(AvailableSpecializations.findSpecialization("MATH"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(5));

        Course.add(courses, AvailableCourses.findCourse("PHYS", 108));
        assertEquals(12, AvailableSpecializations.findPossibleSpecializations(courses).size());
        assertEquals(AvailableSpecializations.findSpecialization("ASTR"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(0));
        assertEquals(AvailableSpecializations.findSpecialization("ATSC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(1));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(2));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC, MATH"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(3));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC, PHYS"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(4));
        assertEquals(AvailableSpecializations.findSpecialization("CPSC, STAT"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(5));
        assertEquals(AvailableSpecializations.findSpecialization("Computational Intelligence and Design"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(6));
        assertEquals(AvailableSpecializations.findSpecialization("Geophysics"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(7));
        assertEquals(AvailableSpecializations.findSpecialization("MASC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(8));
        assertEquals(AvailableSpecializations.findSpecialization("MATH"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(9));
        assertEquals(AvailableSpecializations.findSpecialization("Oceanography and Physics"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(10));
        assertEquals(AvailableSpecializations.findSpecialization("PHYS"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(11));
        
        courses.remove(AvailableCourses.findCourse("MATH", 101));
        assertEquals(2, AvailableSpecializations.findPossibleSpecializations(courses).size());
        assertEquals(AvailableSpecializations.findSpecialization("CPSC"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(0));
        assertEquals(AvailableSpecializations.findSpecialization("Computational Intelligence and Design"),
                AvailableSpecializations.findPossibleSpecializations(courses).get(1));
    }
}
