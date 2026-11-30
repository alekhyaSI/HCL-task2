
package FunctionalTestingTest;
// gui testing
import FunctionalTesting.LoginApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginApplicationTest {

    LoginApplication app = new LoginApplication();

    @Test
    public void testValidLogin() {

        String result = app.login("admin", "1234");

        assertEquals(result, "Login Successful");
    }

    @Test
    public void testInvalidUsername() {

        String result = app.login("user", "1234");

        assertEquals(result, "Invalid Username or Password");
    }

    @Test
    public void testEmptyUsername() {

        String result = app.login("", "1234");

        assertEquals(result, "Username is required");
    }

    @Test
    public void testEmptyPassword() {

        String result = app.login("admin", "");

        assertEquals(result, "Password is required");
    }
}
