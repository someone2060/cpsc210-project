package model;

import static model.UserCourses.getCourses;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exception.CourseNotFoundException;
import model.exception.DuplicateCourseException;
import model.exception.InvalidInputException;

public class UserCoursesTest {
    UserCourses userCourses;
    AvailableCourses availableCourses;

    Course course1;
    Course course2;
    Course course3;

    @BeforeEach
    void runBefore() throws InvalidInputException, IOException {
        userCourses = UserCourses.getInstance();
        availableCourses = AvailableCourses.getInstance();
        UserCourses.reset();

        course1 = new Course("BRUH", 101, 2);
        course2 = new Course("XKCD", 999, 10);
        course3 = new Course("LMAO", 103, 5);
    }

    @Test
    void getInstanceTest() {
        assertEquals(UserCourses.getInstance(), UserCourses.getInstance());
    }

    @Test
    void addCourseTest() throws CourseNotFoundException, DuplicateCourseException {
        assertEquals(getCourses().size(), 0);

        UserCourses.addCourse(AvailableCourses.findCourse("CPSC", 110));

        assertThrowsExactly(CourseNotFoundException.class,
                () -> UserCourses.addCourse(AvailableCourses.findCourse("impossible", -1)));
        assertThrowsExactly(DuplicateCourseException.class,
                () -> UserCourses.addCourse(AvailableCourses.findCourse("CPSC", 110)));

        assertEquals(1, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 110), UserCourses.getCourses().get(0));

        UserCourses.addCourse(AvailableCourses.findCourse("MATH", 101));

        assertEquals(2, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 110), UserCourses.getCourses().get(0));
        assertEquals(AvailableCourses.findCourse("MATH", 101), UserCourses.getCourses().get(1));

        UserCourses.addCourse(AvailableCourses.findCourse("CPSC", 107));

        assertEquals(3, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 107), UserCourses.getCourses().get(0));
        assertEquals(AvailableCourses.findCourse("CPSC", 110), UserCourses.getCourses().get(1));
        assertEquals(AvailableCourses.findCourse("MATH", 101), UserCourses.getCourses().get(2));
    }

    @Test
    void removeCourseTest() throws CourseNotFoundException, DuplicateCourseException {
        assertEquals(0, UserCourses.getCourses().size());

        UserCourses.addCourse(AvailableCourses.findCourse("CPSC", 110));
        UserCourses.addCourse(AvailableCourses.findCourse("MATH", 101));

        assertThrowsExactly(CourseNotFoundException.class,
                () -> UserCourses.removeCourse(AvailableCourses.findCourse("CPSC", 107)));

        UserCourses.removeCourse(AvailableCourses.findCourse("MATH", 101));

        assertEquals(1, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("CPSC", 110), UserCourses.getCourses().get(0));

        UserCourses.addCourse(AvailableCourses.findCourse("PHYS", 118));
        UserCourses.addCourse(AvailableCourses.findCourse("MATH", 101));

        UserCourses.removeCourse(AvailableCourses.findCourse("CPSC", 110));

        assertEquals(2, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("MATH", 101), UserCourses.getCourses().get(0));
        assertEquals(AvailableCourses.findCourse("PHYS", 118), UserCourses.getCourses().get(1));

        UserCourses.removeCourse(1);

        assertEquals(1, UserCourses.getCourses().size());
        assertEquals(AvailableCourses.findCourse("MATH", 101), UserCourses.getCourses().get(0));
    }

    @Test
    void addUnrelatedCourseTest() throws InvalidInputException, CourseNotFoundException {
        assertEquals(0, UserCourses.getUnrelatedCourses().size());

        UserCourses.addUnrelatedCourse(course1);

        assertThrowsExactly(CourseNotFoundException.class,
                () -> UserCourses.addCourse(AvailableCourses.findCourse("impossible", -1)));

        assertEquals(1, UserCourses.getUnrelatedCourses().size());
        assertEquals(course1, UserCourses.getUnrelatedCourses().get(0));

        UserCourses.addUnrelatedCourse(course2);

        assertEquals(2, UserCourses.getUnrelatedCourses().size());
        assertEquals(course1, UserCourses.getUnrelatedCourses().get(0));
        assertEquals(course2, UserCourses.getUnrelatedCourses().get(1));

        UserCourses.addUnrelatedCourse(course3);

        assertEquals(3, UserCourses.getUnrelatedCourses().size());
        assertEquals(course1, UserCourses.getUnrelatedCourses().get(0));
        assertEquals(course3, UserCourses.getUnrelatedCourses().get(1));
        assertEquals(course2, UserCourses.getUnrelatedCourses().get(2));
    }

    @Test
    void removeUnrelatedCourseTest() throws CourseNotFoundException {
        assertEquals(0, UserCourses.getUnrelatedCourses().size());

        UserCourses.addUnrelatedCourse(course1);
        UserCourses.addUnrelatedCourse(course2);

        assertThrowsExactly(CourseNotFoundException.class,
                () -> UserCourses.removeUnrelatedCourse(course3));

        UserCourses.removeUnrelatedCourse(course1);

        assertEquals(1, UserCourses.getUnrelatedCourses().size());
        assertEquals(course2, UserCourses.getUnrelatedCourses().get(0));

        UserCourses.addUnrelatedCourse(course1);
        UserCourses.addUnrelatedCourse(course3);

        UserCourses.removeUnrelatedCourse(course2);

        assertEquals(2, UserCourses.getUnrelatedCourses().size());
        assertEquals(course1, UserCourses.getUnrelatedCourses().get(0));
        assertEquals(course3, UserCourses.getUnrelatedCourses().get(1));
    }

    @Test
    void resetTest() {
        UserCourses.reset();
        assertEquals(0, getCourses().size());
    }
}