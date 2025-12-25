package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class Initializing_webDriverManager {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello and welcome!");
        // System.setProperty("webdriver.chrome.driver", "C:\\Users\\Arun Kumar Sholaraja\\BrowserDrivers\\chromedriver.exe");
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(3000);
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        driver.quit();
    }
}

