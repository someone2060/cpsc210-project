package persistence;

import static org.junit.jupiter.api.Assertions.*;

import model.Course;
import model.CourseRequirement.Connective;
import model.Specialization;

public class JsonTest {
    protected void checkCourse(String name, int id, int credits, Course course) {
        assertEquals(name, course.getName());
        assertEquals(id, course.getId());
        assertEquals(credits, course.getCredits());
    }

    protected void checkSpecialization(Connective connective, String name, String abbreviation, Specialization specialization) {
        assertEquals(connective, specialization.getConnective());
        assertEquals(name, specialization.getName());
        assertEquals(abbreviation, specialization.getAbbreviation());
    }
}
