package com.cartverse.base;

import com.cartverse.utils.ConfigReader;
import com.cartverse.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;


    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver();

        // ADD WAIT HERE

        driver.get(ConfigReader.getProperty("baseUrl"));
    }

/*    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();*/
        }

//🧠 What is happening here?
//Annotation	Purpose
//@BeforeMethod	Runs before each test
//@AfterMethod	Runs after each test
//🎯 Interview Answer
//
//I created a BaseTest class to handle setup and teardown using TestNG annotations, ensuring reusability
// across all test classes.

