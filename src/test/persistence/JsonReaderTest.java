package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.AvailableCourses;
import model.Course;
import model.CourseRequirement;
import model.Specialization;
import model.exception.CourseNotFoundException;
import model.exception.InvalidInputException;
import model.CourseRequirement.Connective;

public class JsonReaderTest extends JsonTest {

    @BeforeEach
    void runBefore() throws InvalidInputException, IOException {
        AvailableCourses.getInstance();
    }

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        assertThrows(IOException.class, () -> reader.readCourses());
    }

    @Test
    void testReaderEmptyCourses() throws IOException, InvalidInputException {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCourses.json");
        List<Course> courses = reader.readCourses();
        assertEquals(0, courses.size());
    }

    @Test
    void testReaderEmptySpecializations() throws IOException, JSONException, InvalidInputException, CourseNotFoundException {
        JsonReader reader = new JsonReader("./data/testReaderEmptySpecializations.json");
        List<Specialization> specializations = reader.readSpecializations();
        assertEquals(0, specializations.size());
    }

    @Test
    void testReaderGeneralCourses() throws IOException, InvalidInputException {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCourses.json");
        List<Course> courses = reader.readCourses();
        assertEquals(4, courses.size());
        checkCourse("CPSC", 107, 3, courses.get(0));
        checkCourse("CPSC", 110, 4, courses.get(1));
        checkCourse("MATH", 101, 3, courses.get(2));
        checkCourse("PHYS", 118, 3, courses.get(3));
    }

    @Test
    void testReaderGeneralSpecializations() throws IOException, JSONException, InvalidInputException, CourseNotFoundException {
        JsonReader reader = new JsonReader("./data/testReaderGeneralSpecializations.json");
        List<Specialization> specializations = reader.readSpecializations();
        assertEquals(2, specializations.size());
        // check specialization 0
        checkSpecialization(Connective.OR, "Computer Science", "CPSC", specializations.get(0));
        assertEquals(2, specializations.get(0).getCourses().size());
        checkCourse("CPSC", 107, 3, specializations.get(0).getCourses().get(0));
        checkCourse("CPSC", 110, 4, specializations.get(0).getCourses().get(1));
        assertEquals(0, specializations.get(0).getCourseRequirements().size());
        // check specialization 1
        checkSpecialization(Connective.AND, "Physics", "PHYS", specializations.get(1));
        assertEquals(0, specializations.get(1).getCourses().size());
        assertEquals(2, specializations.get(1).getCourseRequirements().size());

        CourseRequirement courseRequirement = specializations.get(1).getCourseRequirements().get(0);
        assertEquals(Connective.OR, courseRequirement.getConnective());
        assertEquals(2, courseRequirement.getCourses().size());
        checkCourse("MATH", 101, 3, courseRequirement.getCourses().get(0));
        checkCourse("MATH", 121, 4, courseRequirement.getCourses().get(1));
        assertEquals(0, courseRequirement.getCourseRequirements().size());

        courseRequirement = specializations.get(1).getCourseRequirements().get(1);
        assertEquals(Connective.OR, courseRequirement.getConnective());
        assertEquals(1, courseRequirement.getCourses().size());
        checkCourse("PHYS", 108, 3, courseRequirement.getCourses().get(0));
        assertEquals(2, courseRequirement.getCourseRequirements().size());

        CourseRequirement courseRequirement2 = courseRequirement.getCourseRequirements().get(0);
        assertEquals(Connective.AND, courseRequirement2.getConnective());
        assertEquals(2, courseRequirement2.getCourses().size());
        checkCourse("PHYS", 118, 3, courseRequirement2.getCourses().get(0));
        checkCourse("PHYS", 119, 1, courseRequirement2.getCourses().get(1));
        assertEquals(0, courseRequirement2.getCourseRequirements().size());

        courseRequirement2 = courseRequirement.getCourseRequirements().get(1);
        assertEquals(Connective.AND, courseRequirement2.getConnective());
        assertEquals(2, courseRequirement2.getCourses().size());
        checkCourse("PHYS", 158, 3, courseRequirement2.getCourses().get(0));
        checkCourse("PHYS", 159, 1, courseRequirement2.getCourses().get(1));
        assertEquals(0, courseRequirement2.getCourseRequirements().size());
    }
}
