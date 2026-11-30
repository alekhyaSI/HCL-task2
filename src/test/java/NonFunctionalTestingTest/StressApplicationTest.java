package NonFunctionalTestingTest;

import NonFunctionalTesting.StressApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class StressApplicationTest {

    @Test
    public void testMultipleWithdrawals() {

        StressApplication bank = new StressApplication();

        int totalRequests = 100;

        int successCount = 0;

        for (int i = 1; i <= totalRequests; i++) {

            boolean result = bank.withdraw(100);

            if (result) {
                successCount++;
            }
        }

        System.out.println("Total Requests: " + totalRequests);

        System.out.println("Successful Requests: "
                + successCount);

        System.out.println("Final Balance: "
                + bank.getBalance());

        assertEquals(successCount, 100);

        assertEquals(bank.getBalance(), 90000);
    }
}

