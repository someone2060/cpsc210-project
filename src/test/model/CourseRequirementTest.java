package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.CourseRequirement.Connective;
import model.exception.InvalidInputException;

public class CourseRequirementTest {
    CourseRequirement courseRequirement;
    Course course1;
    Course course2;
    Course course3;
    Course course4;
    Course course5;
    CourseRequirement courseRequirement1;
    CourseRequirement courseRequirement2;
    List<Course> courses;

    @BeforeEach
    void runBefore() throws InvalidInputException {
        courseRequirement = new CourseRequirement(new CourseRequirementBuilder(Connective.AND));

        course1 = new Course("CPSC", 210, 4);
        course2 = new Course("MATH", 101, 3);

        course3 = new Course("WOIF", 101, 3);
        course4 = new Course("VIFD", 140, 3);
        course5 = new Course("OIER", 103, 3);

        courseRequirement1 = new CourseRequirement(
                new CourseRequirementBuilder(Connective.OR)
                        .addCourse(course1)
                        .addCourse(course2)
                        .addCourse(course3));
        courseRequirement2 = new CourseRequirement(
                new CourseRequirementBuilder(Connective.AND)
                        .addCourse(course4)
                        .addCourse(course5)
                        .addCourseRequirement(courseRequirement1));

        courses = new ArrayList<>();
    }

    @Test
    void constructorTest() {
        assertEquals(0, courseRequirement.getCourses().size());
        assertEquals(0, courseRequirement.getCourseRequirements().size());
        assertEquals(Connective.AND, courseRequirement.getConnective());

        assertEquals(3, courseRequirement1.getCourses().size());
        assertEquals(course1, courseRequirement1.getCourses().get(0));
        assertEquals(course2, courseRequirement1.getCourses().get(1));
        assertEquals(course3, courseRequirement1.getCourses().get(2));
        assertEquals(0, courseRequirement1.getCourseRequirements().size());
        assertEquals(Connective.OR, courseRequirement1.getConnective());

        assertEquals(2, courseRequirement2.getCourses().size());
        assertEquals(course5, courseRequirement2.getCourses().get(0));
        assertEquals(course4, courseRequirement2.getCourses().get(1));
        assertEquals(1, courseRequirement2.getCourseRequirements().size());
        assertEquals(courseRequirement1, courseRequirement2.getCourseRequirements().get(0));
        assertEquals(Connective.AND, courseRequirement2.getConnective());
    }

    @Test
    void fulfillsRequirementTest() {
        assertTrue(courseRequirement.fulfillsRequirement(courses));
        assertFalse(courseRequirement1.fulfillsRequirement(courses));

        Course.add(courses, course1);
        assertTrue(courseRequirement.fulfillsRequirement(courses));
        assertTrue(courseRequirement1.fulfillsRequirement(courses));

        courses.remove(course1);
        Course.add(courses, course3);
        assertTrue(courseRequirement1.fulfillsRequirement(courses));
        assertFalse(courseRequirement2.fulfillsRequirement(courses));

        Course.add(courses, course4);
        assertFalse(courseRequirement2.fulfillsRequirement(courses));

        Course.add(courses, course5);
        assertTrue(courseRequirement2.fulfillsRequirement(courses));

        courses.remove(course3);
        assertFalse(courseRequirement2.fulfillsRequirement(courses));
        assertFalse(courseRequirement1.fulfillsRequirement(courses));
    }
}
