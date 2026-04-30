package com.cartverse.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public static WebDriver initDriver() {

        String browser = ConfigReader.getProperty("browser");
        WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else {
            throw new RuntimeException("Browser not supported");
        }

        driver.manage().window().maximize();
        return driver;
    }
}
//🧠 Why DriverFactory?
//
//👉 Central place to:
//
//Initialize browser
//Handle multiple browsers later
//🎯 Interview Answer
//
//I implemented a DriverFactory class to centralize WebDriver initialization and support scalability for
// multiple browsers.
