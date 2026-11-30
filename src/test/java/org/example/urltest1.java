
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class urltest1 {

    @Test  // Tells TestNG to execute this method as a test
    public void test1() {  // Method name with parentheses

        // Print a message in the console
        System.out.println("Verification of Amazon URL");

        // Declare a WebDriver reference to control the browser
        WebDriver driver;

        // Configure ChromeDriver before launching Chrome
        WebDriverManager.chromedriver().setup();

        // Create a ChromeDriver object and launch Chrome
        driver = new ChromeDriver();

        // Open Amazon India
        driver.get("https://www.amazon.in");

        // Print the current URL
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Close the browser window
        driver.close();
    }
}
