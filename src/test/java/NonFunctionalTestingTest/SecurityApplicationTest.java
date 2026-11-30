package NonFunctionalTestingTest;


import NonFunctionalTesting.SecurityApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class SecurityApplicationTest {

    SecurityApplication app = new SecurityApplication();

    @Test
    public void testValidLogin() {

        boolean result = app.login("admin", "Secure123");

        assertTrue(result);
    }

    @Test
    public void testInvalidPassword() {

        boolean result = app.login("admin", "wrong123");

        assertFalse(result);
    }

    @Test
    public void testInvalidUsername() {

        boolean result = app.login("user", "Secure123");

        assertFalse(result);
    }

    @Test
    public void testUnauthorizedAccess() {

        String result = app.accessAccount(false);

        assertEquals(result, "Unauthorized Access Denied");
    }

    @Test
    public void testAuthorizedAccess() {

        String result = app.accessAccount(true);

        assertEquals(result, "Account Access Granted");
    }
}

