package NonFunctionalTesting;

public class BrowserApplication {

    public boolean checkBrowser(String browser) {

        if (browser == null) {
            return false;
        }

        if (browser.equalsIgnoreCase("Chrome") ||
                browser.equalsIgnoreCase("Firefox") ||
                browser.equalsIgnoreCase("Edge") ||
                browser.equalsIgnoreCase("Safari")) {

            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        BrowserApplication app = new BrowserApplication();

        String browser = "Chrome";

        System.out.println("===== BROWSER COMPATIBILITY =====");

        System.out.println("Browser: " + browser);

        boolean result = app.checkBrowser(browser);

        System.out.println("Browser Support: " + result);
    }
}

