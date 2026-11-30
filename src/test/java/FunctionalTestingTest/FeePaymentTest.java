
package FunctionalTestingTest;
//acceptance testing
import FunctionalTesting.FeePayment;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FeePaymentTest {

    FeePayment payment = new FeePayment();

    @Test
    public void testValidStudentPayment() {

        String result = payment.payFee("KL123", 25000);

        assertEquals(result, "Payment Successful");
    }

    @Test
    public void testInvalidStudentID() {

        String result = payment.payFee("", 25000);

        assertEquals(result, "Invalid Student ID");
    }

    @Test
    public void testInvalidFeeAmount() {

        String result = payment.payFee("KL123", 0);

        assertEquals(result, "Invalid Fee Amount");
    }
}
