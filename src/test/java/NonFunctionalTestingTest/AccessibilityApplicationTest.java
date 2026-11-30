package NonFunctionalTestingTest;




import NonFunctionalTesting.AccessibilityApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class AccessibilityApplicationTest {

    AccessibilityApplication app =
            new AccessibilityApplication();

    @Test
    public void testValidAltText() {

        assertTrue(app.checkAltText("College Logo"));
    }

    @Test
    public void testMissingAltText() {

        assertFalse(app.checkAltText(""));
    }

    @Test
    public void testValidButtonLabel() {

        assertTrue(app.checkButtonLabel("Submit"));
    }

    @Test
    public void testInvalidButtonLabel() {

        assertFalse(app.checkButtonLabel(""));
    }

    @Test
    public void testValidColorContrast() {

        assertTrue(app.checkColorContrast(4.8));
    }

    @Test
    public void testLowColorContrast() {

        assertFalse(app.checkColorContrast(2.5));
    }
}

