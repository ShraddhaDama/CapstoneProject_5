package com.wordpress.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseCase {

    public static WebDriver driver;
    
    public static void setup() {
        WebDriverManager.chromedriver().setup();
        
        driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://wordpress.org/");
    }
    
    public void closeBrowser() {
        driver.quit();
    }
}