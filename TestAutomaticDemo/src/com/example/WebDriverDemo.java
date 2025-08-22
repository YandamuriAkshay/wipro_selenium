package com.example;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        System.out.println("Starting........");

        driver.get("https://www.calculator.net");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(500));

        // Click 5
        driver.findElement(By.xpath("//span[text()='5']")).click();
        // Click +
        driver.findElement(By.xpath("//span[text()='+']")).click();
        // Click 5 again
        driver.findElement(By.xpath("//span[text()='5']")).click();
        // Click =
        driver.findElement(By.xpath("//span[text()='=']")).click();

        // Get result
        String res = driver.findElement(By.id("sciOutPut")).getText();
        System.out.println("Result is: " + res);

        if (res.trim().equals("10")) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        driver.quit();
        System.out.println("Closed Browser.........");
    }
}
