package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;

public class AvailableCoursesTest {
    
    @BeforeEach
    void runBefore() throws InvalidInputException, IOException {
        AvailableCourses.getInstance();
    }
    
    @Test
    void getInstanceTest() throws InvalidInputException, IOException {
        assertEquals(AvailableCourses.getInstance(), AvailableCourses.getInstance());
    }

    @Test
    void findCourseTest() throws CourseNotFoundException {
        assertEquals(4, AvailableCourses.findCourse("CPSC", 110).getCredits());
        assertEquals(110, AvailableCourses.findCourse("CPSC", 110).getId());
        assertEquals("CPSC", AvailableCourses.findCourse("CPSC", 110).getName());

        assertThrowsExactly(CourseNotFoundException.class, () -> AvailableCourses.findCourse("impossible", 20));
        assertThrowsExactly(CourseNotFoundException.class, () -> AvailableCourses.findCourse("CPSC", 106));
    }

    @Test
    void stringToCourseTest() throws CourseNotFoundException, InvalidInputException {
        assertEquals(AvailableCourses.findCourse("CPSC", 110), AvailableCourses.stringToCourse("CPSC110"));
        assertEquals(AvailableCourses.findCourse("PHYS", 159), AvailableCourses.stringToCourse("phys159"));

        assertThrowsExactly(InvalidInputException.class, () -> AvailableCourses.stringToCourse("lmao"));
        assertThrowsExactly(InvalidInputException.class, () -> AvailableCourses.stringToCourse("svnltrs"));
        assertThrowsExactly(CourseNotFoundException.class, () -> AvailableCourses.stringToCourse("cpsc121"));
        assertThrowsExactly(CourseNotFoundException.class, () -> AvailableCourses.stringToCourse("ECON101"));
    }
}
