package com.wordpress.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PhotoDirectoryPage {
    WebDriver driver;
    
    public PhotoDirectoryPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void searchPhoto(String photoName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("wp-block-search__input-8")).sendKeys(photoName);
        driver.findElement(By.xpath("//*[@id=\"wp--skip-link--target\"]/div/div[1]/div[1]/div[1]/form/div/button")).click();
    }
    
    By images = By.xpath("//img");
    
    public boolean areImageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(images));
        return driver.findElements(images).size() > 0;
    }
}