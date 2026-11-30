package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

public class verifyurl3 {
        public static void main(String[] args) {
            System.out.println("Verification of youtube url");
            WebDriver driver;//it is a  interface to work with selenium
            WebDriverManager.firefoxdriver().setup();

            driver=new FirefoxDriver();
            driver.get("https://www.youtube.com");
            //driver.close();

        }


}
