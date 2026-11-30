
package FunctionalTestingTest;
//smoke testing
import FunctionalTesting.ShoppingApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ShoppingApplicationTest {

    ShoppingApplication app = new ShoppingApplication();

    @Test
    public void testApplicationLaunch() {

        assertTrue(app.applicationLaunch());
    }

    @Test
    public void testLogin() {

        String result = app.login("admin", "1234");

        assertEquals(result, "Login Successful");
    }

    @Test
    public void testProductSearch() {

        assertTrue(app.searchProduct("Laptop"));
    }

    @Test
    public void testAddToCart() {

        assertTrue(app.addToCart(1));
    }
}
