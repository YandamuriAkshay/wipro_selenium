package com.example.navigation;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptDemo {

    public static void main(String[] args) {

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        // Open a test page with alerts
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Implicit wait
        WebElement ele = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button"));
        ele.click();
        Alert alt = driver.switchTo().alert();
        System.out.println("Prompt Alert Text: " + alt.getText());
        alt.sendKeys("Hello from Selenium!");
        alt.accept();

        // Close browser
//        driver.quit();
    }
}
