package com.example.locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByLinkTextDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create ChromeDriver instance
        WebDriver driver = new ChromeDriver();

        // Navigate to the target page
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // Wait for page elements to load
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        // Locate the link using link text and click it
        WebElement linkText = driver.findElement(By.linkText("Return to index"));
        linkText.click();

        // Wait after clicking
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        // Close browser
        driver.quit();
	}

}
