package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class urltest2 {

@Test

        public void test2() {
            System.out.println("Verification of Google url");
            WebDriver driver;//it is a  interface to work with selenium
            WebDriverManager.edgedriver().setup();

            driver=new EdgeDriver();
            driver.get("https://www.google.com");
            driver.close();

        }
    }





