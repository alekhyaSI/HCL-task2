package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class urltest3 {
    @Test
        public  void test3() {
            System.out.println("Verification of youtube url");
            WebDriver driver;//it is a  interface to work with selenium
            WebDriverManager.firefoxdriver().setup();

            driver=new FirefoxDriver();
            driver.get("https://www.youtube.com");
            driver.close();

        }


    }


