
package FunctionalTestingTest;
//alpha and beta testing
import FunctionalTesting.FoodOrder;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FoodOrderTest {

    FoodOrder order = new FoodOrder();

    @Test
    public void testValidOrder() {
        String result = order.placeOrder("Pizza", 2);

        assertEquals(result, "Order Placed Successfully");
    }

    @Test
    public void testInvalidFood() {
        String result = order.placeOrder("", 2);

        assertEquals(result, "Invalid Food");
    }

    @Test
    public void testInvalidQuantity() {
        String result = order.placeOrder("Pizza", 0);

        assertEquals(result, "Invalid Quantity");
    }
}
