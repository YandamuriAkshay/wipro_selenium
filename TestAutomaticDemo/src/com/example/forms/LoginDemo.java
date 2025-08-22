package com.example.forms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

        // Open the login page
        driver.get("https://www.selenium.dev/selenium/web/login.html");

        // Enter username
        driver.findElement(By.xpath("//*[@id=\"username-field\"]")).sendKeys("admin");

        // Enter password
        driver.findElement(By.xpath("//*[@id=\"password-field\"]")).sendKeys("admin123");

        // Click login button
        driver.findElement(By.xpath("//*[@id=\"login-form-submit\"]")).click();
	}

}
