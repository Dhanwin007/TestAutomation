package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.findElement(By.id("username")).sendKeys("student");
        Thread.sleep(6000);
        driver.findElement(By.id("password")).sendKeys("Password123");
        Thread.sleep(7000);
        driver.findElement(By.id("submit")).click();
    }
}
