package com.example.forms;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

    public static void main(String[] args) {
        
        // Create a new instance of Chrome browser
        WebDriver driver = new ChromeDriver();
        
        // Maximise the browser window
        driver.manage().window().maximize();
        
        // Set an implicit wait of 5 seconds (to handle element load delays)
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
        
        // Open a sample drag-and-drop page provided by Selenium
        driver.get("https://www.selenium.dev/selenium/web/dragAndDropTest.html");
        
        // Locate the source element (the item to be dragged)
        WebElement srcEle = driver.findElement(By.id("test1"));
        
        // Locate the target element (where the item will be dropped)
        WebElement targetEle = driver.findElement(By.id("test3"));
        
        // Create an Actions class object to perform complex user interactions
        Actions a = new Actions(driver);
        
        // Perform drag and drop operation: drag srcEle and drop it onto targetEle
        a.dragAndDrop(srcEle, targetEle).build().perform();
        
        // (Optional) Close the browser after operation
        // driver.quit();
    }
}
