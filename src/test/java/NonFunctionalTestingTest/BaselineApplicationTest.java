package NonFunctionalTestingTest;

import NonFunctionalTesting.BaselineApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class BaselineApplicationTest {

    @Test
    public void testExecutionTime() {

        BaselineApplication app = new BaselineApplication();

        long executionTime = app.calculateExecutionTime();

        System.out.println("Measured Time: "
                + executionTime + " milliseconds");

        assertTrue(executionTime >= 0);
    }
}
