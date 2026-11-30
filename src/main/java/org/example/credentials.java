package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class credentials {
    public static void main(String[] args) {
        System.out.println("Verification of github url");
        WebDriver driver;//it is a  interface to work with selenium
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.get("https://www.github.com/login/");
        //driver.close();
        driver.findElement(By.id("login_field")).sendKeys("alekhyaSI");
        driver.findElement(By.id("password")).sendKeys("Mangadevi@14");
        driver.findElement(By.name("commit")).submit();

    }


}


