package com.PM.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
    protected static WebDriver driver;


    public void initializeDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }


    public void openURL(String url) {
        driver.get(url);
    }


    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}


