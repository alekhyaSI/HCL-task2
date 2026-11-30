
package FunctionalTestingTest;
//data integrity testing
import FunctionalTesting.StudentManagement;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class StudentManagementTest {

    @Test
    public void testInitialStudentDetails() {

        StudentManagement student =
                new StudentManagement(101, "Alekhya", 25000);

        assertEquals(student.getStudentId(), 101);
        assertEquals(student.getStudentName(), "Alekhya");
        assertEquals(student.getFee(), 25000.0);
    }

    @Test
    public void testUpdateFee() {

        StudentManagement student =
                new StudentManagement(101, "Alekhya", 25000);

        student.updateFee(30000);

        assertEquals(student.getFee(), 30000.0);
    }

    @Test
    public void testInvalidFee() {

        StudentManagement student =
                new StudentManagement(101, "Alekhya", 25000);

        student.updateFee(-500);

        assertEquals(student.getFee(), 25000.0);
    }

    @Test
    public void testUpdateName() {

        StudentManagement student =
                new StudentManagement(101, "Alekhya", 25000);

        student.updateName("Anu");

        assertEquals(student.getStudentName(), "Anu");
    }
}
