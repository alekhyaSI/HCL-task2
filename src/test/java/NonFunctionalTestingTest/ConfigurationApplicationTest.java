package NonFunctionalTestingTest;
import NonFunctionalTesting.ConfigurationApplication;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ConfigurationApplicationTest {

    ConfigurationApplication app =
            new ConfigurationApplication();

    @Test
    public void testSupportedJavaVersion() {

        assertTrue(app.checkJavaVersion(17));
    }

    @Test
    public void testUnsupportedJavaVersion() {

        assertFalse(app.checkJavaVersion(11));
    }

    @Test
    public void testWindowsConfiguration() {

        assertEquals(
                app.checkOperatingSystem("Windows"),
                "Supported OS"
        );
    }

    @Test
    public void testLinuxConfiguration() {

        assertEquals(
                app.checkOperatingSystem("Linux"),
                "Supported OS"
        );
    }

    @Test
    public void testUnsupportedOS() {

        assertEquals(
                app.checkOperatingSystem("Android"),
                "Unsupported OS"
        );
    }
}

