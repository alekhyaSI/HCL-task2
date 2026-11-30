package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShot {
    public static void main(String[] args) throws IOException {
        System.out.println("Verification of github url");

        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.github.com/login/");

        driver.findElement(By.id("login_field")).sendKeys("alekhyaSI");
        driver.findElement(By.id("password")).sendKeys("Alekhya@14");

        driver.findElement(By.name("commit")).click();

        TakesScreenshot ts=(TakesScreenshot) driver;
        File screenshot=ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File("C:\\Users\\Hp\\Documents\\HCL\\HCLTRAINING\\Screenshots\\InvalidCredentials.png")
        );
    }
}
