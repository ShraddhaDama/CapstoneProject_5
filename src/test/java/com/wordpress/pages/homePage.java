package com.wordpress.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class homePage {

    WebDriver driver;
    
    // constructor
    public homePage(WebDriver driver) {
        this.driver = driver;
    }
    
    // get title
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    // click get wordpress
    public void clickGetWordPress() {
        driver.findElement(By.linkText("Get WordPress")).click();
    }
    
    public void clickCommunity() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

   
         driver.findElement(By.xpath("//*[@id=\"modal-1-content\"]/ul/li[6]/button/span")).click();
           
  
    }

    public void clickPhotoDirectory() {
        driver.findElement(By.xpath("//a[normalize-space()='Photo Directory']")).click();
    }

}