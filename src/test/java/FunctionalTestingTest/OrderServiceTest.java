package FunctionalTestingTest;
// Integration testing
import FunctionalTesting.OrderService;
import org.testng.annotations.Test;

import static junit.framework.Assert.assertEquals;

public class OrderServiceTest {

    OrderService order= new OrderService();
    @Test
    public void testSuccessfulOrder(){
        assertEquals(order.placeOrder(1000), "Order Confirmed");

    }
    @Test
    public void testfailedOrder(){
        assertEquals(order.placeOrder(0),"Order Failed");
    }
}
