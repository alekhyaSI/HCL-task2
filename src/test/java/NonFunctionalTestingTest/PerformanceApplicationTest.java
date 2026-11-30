package NonFunctionalTestingTest;



import NonFunctionalTesting.PerformanceApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class PerformanceApplicationTest {

    @Test
    public void testStudentSearch() {

        PerformanceApplication app =
                new PerformanceApplication();

        long startTime = System.currentTimeMillis();

        String result = app.searchStudent(101);

        long endTime = System.currentTimeMillis();

        long responseTime = endTime - startTime;

        System.out.println("Response Time: "
                + responseTime + " milliseconds");

        assertEquals(result, "Student Found");

        assertTrue(responseTime < 1000,
                "Response time exceeded 1 second");
    }
}

