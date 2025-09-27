package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.AvailableCourses;
import model.Course;
import model.exception.InvalidInputException;

public class JsonWriterTest extends JsonTest {

    @BeforeEach
    void runBefore() throws InvalidInputException, IOException {
        AvailableCourses.getInstance();
    }

    @Test
    void testWriterInvalidFile() {
        assertThrows(IOException.class, () -> {
            JsonWriter jsonWriter = new JsonWriter("./data/my\0illegal:fileName.json");
            jsonWriter.open();
        });
    }

    @Test
    void testWriterEmptyCourses() throws IOException, InvalidInputException {
        List<Course> courses = new ArrayList<>();
        JsonWriter writer = new JsonWriter("./data/testWriterEmptyCourses.json");
        writer.open();
        writer.write(courses);
        writer.close();

        JsonReader reader = new JsonReader("./data/testWriterEmptyCourses.json");
        courses = reader.readCourses();
        assertEquals(0, courses.size());
    }

    @Test
    void testWriterGeneralWorkroom() throws IOException, InvalidInputException {
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("CPSC", 107, 3));
        courses.add(new Course("CPSC", 110, 4));
        courses.add(new Course("MATH", 101, 3));
        courses.add(new Course("PHYS", 118, 3));
        JsonWriter writer = new JsonWriter("./data/testWriterGeneralCourses.json");
        writer.open();
        writer.write(courses);
        writer.close();

        JsonReader reader = new JsonReader("./data/testWriterGeneralCourses.json");
        courses = reader.readCourses();
        assertEquals(4, courses.size());
        checkCourse("CPSC", 107, 3, courses.get(0));
        checkCourse("CPSC", 110, 4, courses.get(1));
        checkCourse("MATH", 101, 3, courses.get(2));
        checkCourse("PHYS", 118, 3, courses.get(3));
    }
}
