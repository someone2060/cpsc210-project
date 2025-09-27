package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exception.InvalidInputException;

public class CourseTest {
    Course course1;
    Course course2;
    Course course3;

    List<Course> loc;
    
    @BeforeEach
    void runBefore() throws InvalidInputException {
        course1 = new Course("CPSC", 210, 4);
        course2 = new Course("CPSC", 110, 4);
        course3 = new Course("MATH", 110, 3);
        loc = new ArrayList<>();
    }
    
    @Test
    public void constructorTest() {
        assertEquals("CPSC", course1.getName());
        assertEquals(210, course1.getId());
        assertEquals(4, course1.getCredits());

        assertThrowsExactly(InvalidInputException.class, () -> new Course("WRONG", 210, 4));
        assertThrowsExactly(InvalidInputException.class, () -> new Course("CPSC", 99, 4));
        assertThrowsExactly(InvalidInputException.class, () -> new Course("CPSC", 1000, 4));
        assertThrowsExactly(InvalidInputException.class, () -> new Course("CPSC", 210, 0));
    }

    @Test
    public void displayTest() {
        assertEquals("CPSC 210", course1.display());
        assertEquals("CPSC 210", course1.display(false));
        assertEquals("CPSC 210 (4)", course1.display(true));
    }

    @Test
    public void compareToTest() throws InvalidInputException {
        assertEquals(0, course1.compareTo(course1));

        assertEquals(1, course1.compareTo(course2));
        assertEquals(-1, course2.compareTo(course1));

        assertEquals(-1, course2.compareTo(course3));
        assertEquals(1, course3.compareTo(course2));

        assertEquals(0, course1.compareTo(new Course("CPSC", 210, 5)));
    }

    @Test
    public void addTest() {
        Course.add(loc, course2);

        assertEquals(1, loc.size());
        assertEquals(course2, loc.get(0));

        Course.add(loc, course3);
        
        assertEquals(2, loc.size());
        assertEquals(course2, loc.get(0));
        assertEquals(course3, loc.get(1));

        Course.add(loc, course1);
        
        assertEquals(3, loc.size());
        assertEquals(course2, loc.get(0));
        assertEquals(course1, loc.get(1));
        assertEquals(course3, loc.get(2));
    }
    
    @Test
    public void equalsTest() throws InvalidInputException {
        assertTrue(course1.equals(course1));
        assertFalse(course1.equals(null));
        assertFalse(course1.equals(loc));
        assertFalse(course1.equals(course2));
        assertFalse(course1.equals(course3));
        assertTrue(course1.equals(new Course("CPSC", 210, 5)));
    }
}
