
package org.example; // Defines the package where this Java class belongs.

// Imports WebDriverManager to manage the ChromeDriver executable.
import io.github.bonigarcia.wdm.WebDriverManager;

// Imports WebDriver interface to control the browser using Selenium.
import org.openqa.selenium.WebDriver;

// Imports ChromeDriver class to launch and control Google Chrome.
import org.openqa.selenium.chrome.ChromeDriver;

public class verifyurl {

    public static void main(String[] args) {

        // Prints a message in the console to identify the test.
        System.out.println("Verification of Amazon URL");

        // Declares a WebDriver reference to control the browser.
        // WebDriver is an interface implemented by ChromeDriver.
        WebDriver driver;

        // Automatically downloads/configures the compatible ChromeDriver
        // needed for Selenium to communicate with Google Chrome.
        //WebDriverManager — A library that helps manage browser driver executables.
        //.chromedriver() — Selects ChromeDriver, which Selenium uses to communicate with Google Chrome.
        //.setup() — Downloads or configures the appropriate ChromeDriver executable so Selenium can use it.
        WebDriverManager.chromedriver().setup();
//WebDriverManager.edgedriver().setup();
        // Creates a ChromeDriver object and launches the Chrome browser.
        // The driver reference can now control the browser.
        //driver — A reference variable used to control the browser.
        //new — Creates a new object.
        //ChromeDriver() — Calls the constructor of the ChromeDriver class to initialize browser automation.
        driver = new ChromeDriver();
//driver = new EdgeDriver();
        // Opens Amazon India in the Chrome browser.
        driver.get("https://www.amazon.in");

        // Closes the current browser window after opening the URL.
        driver.close();
    }
}
