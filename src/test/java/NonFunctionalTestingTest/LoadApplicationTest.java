package NonFunctionalTestingTest;

import NonFunctionalTesting.LoadApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoadApplicationTest {

    @Test
    public void testMultipleLoginRequests() {

        LoadApplication app = new LoadApplication();

        int totalRequests = 100;

        int successCount = 0;

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= totalRequests; i++) {

            boolean result = app.login("admin", "1234");

            if (result) {
                successCount++;
            }
        }

        long endTime = System.currentTimeMillis();

        long totalTime = endTime - startTime;

        System.out.println("Total Requests: " + totalRequests);

        System.out.println("Successful Requests: "
                + successCount);

        System.out.println("Total Time: " + totalTime
                + " milliseconds");

        assertEquals(successCount, totalRequests);
    }
}

