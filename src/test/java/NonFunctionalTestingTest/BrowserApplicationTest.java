package NonFunctionalTestingTest;


import NonFunctionalTesting.BrowserApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class BrowserApplicationTest {

    BrowserApplication app = new BrowserApplication();

    @Test
    public void testChrome() {

        assertTrue(app.checkBrowser("Chrome"));
    }

    @Test
    public void testFirefox() {

        assertTrue(app.checkBrowser("Firefox"));
    }

    @Test
    public void testEdge() {

        assertTrue(app.checkBrowser("Edge"));
    }

    @Test
    public void testSafari() {

        assertTrue(app.checkBrowser("Safari"));
    }

    @Test
    public void testUnsupportedBrowser() {

        assertFalse(app.checkBrowser("Opera"));
    }

    @Test
    public void testNullBrowser() {

        assertFalse(app.checkBrowser(null));
    }
}

