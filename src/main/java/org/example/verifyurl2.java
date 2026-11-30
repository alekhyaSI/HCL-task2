package org.example;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class verifyurl2 {



    public static void main(String[] args) {
        System.out.println("Verification of Google url");
        WebDriver driver;//it is a  interface to work with selenium
        WebDriverManager.edgedriver().setup();

        driver=new EdgeDriver();
        driver.get("https://www.google.com");
        //driver.close();

    }
        }



