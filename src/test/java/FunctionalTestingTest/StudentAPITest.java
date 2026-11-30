
package FunctionalTestingTest;
//api testing
import FunctionalTesting.StudentAPI;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class StudentAPITest {

    StudentAPI api = new StudentAPI();

    @Test
    public void testGetStudent() {

        String response = api.getStudent(101);

        assertEquals(response, "Student Name: Alekhya");
    }

    @Test
    public void testInvalidStudent() {

        String response = api.getStudent(999);

        assertEquals(response, "Student Not Found");
    }

    @Test
    public void testCreateStudent() {

        String response = api.createStudent("Rahul");

        assertEquals(response, "Student Created Successfully");
    }

    @Test
    public void testInvalidStudentName() {

        String response = api.createStudent("");

        assertEquals(response, "Invalid Student Name");
    }
}
