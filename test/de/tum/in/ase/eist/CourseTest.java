package de.tum.in.ase.eist;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

class CourseTest {

	// TODO 1: Test getCourseTitle()
    @Test
    void testGetCourseTitle() {
        Course course = new Course("Software Engineering");
        assertEquals("Software Engineering", course.getTitle());
    }
	// TODO 2: Test getNumberOfAttendees()
    @Test
    void testThreeAttendees() {
        Course course = new Course("Software Engineering");

        assertEquals(0, course.getNumberOfAttendees());

        List<Student> attendees = new ArrayList<>();
        attendees.add(new Student("Alice", "Smith", "2000-01-01", "Computer Science", "Mathematics"));
        attendees.add(new Student("Bob", "Johnson", "2001-02-02", "Electrical Engineering", "Physics"));
        attendees.add(new Student("Charlie", "Brown", "2002-03-03", "Mechanical Engineering", "Chemistry"));
        course.setAttendees(attendees);
        assertEquals(3, course.getNumberOfAttendees());
    }
    @Test
    void testNoAttendees() {
        Course course = new Course("Software Engineering");
        assertEquals(0, course.getNumberOfAttendees());
    }


}