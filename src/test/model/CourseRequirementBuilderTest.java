package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.CourseRequirement.Connective;
import model.exception.InvalidInputException;

public class CourseRequirementBuilderTest {
    CourseRequirementBuilder courseRequirementBuilder;
    Course course1;
    Course course2;
    CourseRequirement courseRequirement1;
    CourseRequirement courseRequirement2;

    @BeforeEach
    void runBefore() throws InvalidInputException {
        courseRequirementBuilder = new CourseRequirementBuilder(Connective.AND);

        course1 = new Course("CPSC", 210, 4);
        course2 = new Course("MATH", 101, 3);

        courseRequirement1 = new CourseRequirement(new CourseRequirementBuilder(Connective.AND));
        courseRequirement2 = new CourseRequirement(new CourseRequirementBuilder(Connective.OR));
    }

    @Test
    void constructorTest() {
        assertEquals(Connective.AND, courseRequirementBuilder.getConnective());
        assertTrue(courseRequirementBuilder.getCourseRequirements().isEmpty());
        assertTrue(courseRequirementBuilder.getCourses().isEmpty());
    }

    @Test
    void addCourseTest() {
        assertEquals(0, courseRequirementBuilder.getCourses().size());

        courseRequirementBuilder = courseRequirementBuilder.addCourse(course2);

        assertEquals(1, courseRequirementBuilder.getCourses().size());
        assertEquals(course2, courseRequirementBuilder.getCourses().get(0));

        courseRequirementBuilder = courseRequirementBuilder.addCourse(course1);

        assertEquals(2, courseRequirementBuilder.getCourses().size());
        assertEquals(course1, courseRequirementBuilder.getCourses().get(0));
        assertEquals(course2, courseRequirementBuilder.getCourses().get(1));
    }

    @Test
    void addCourseRequirementTest() {
        assertEquals(0, courseRequirementBuilder.getCourseRequirements().size());

        courseRequirementBuilder = courseRequirementBuilder.addCourseRequirement(courseRequirement1);

        assertEquals(1, courseRequirementBuilder.getCourseRequirements().size());
        assertEquals(courseRequirement1, courseRequirementBuilder.getCourseRequirements().get(0));

        courseRequirementBuilder = courseRequirementBuilder.addCourseRequirement(courseRequirement2);

        assertEquals(2, courseRequirementBuilder.getCourseRequirements().size());
        assertEquals(courseRequirement1, courseRequirementBuilder.getCourseRequirements().get(0));
        assertEquals(courseRequirement2, courseRequirementBuilder.getCourseRequirements().get(1));
    }
}
