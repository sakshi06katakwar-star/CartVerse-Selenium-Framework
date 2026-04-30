package com.cartverse.pages;

import com.cartverse.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.bouncycastle.oer.its.ieee1609dot2.CertificateId.name;

public class FormPage {
    WebDriver driver;
    WaitUtil wait;

    // Constructor
    public FormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);//connect page with browser
    }

    // Locators    Store element references
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By femaleRadio = By.id("female");
    private By sundayCheckBox = By.id("sunday");

    // Actions (Methods)   Perform actions on elements
    /*public void enterName(String name) {
        wait.waitForElement(nameField);
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.waitForElement(emailField);
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        wait.waitForElement(phoneField);
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void selectGender() {
        wait.waitForElement(femaleRadio);
        driver.findElement(femaleRadio).click();
    }

    public void selectDay() {
        wait.waitForElement(sundayCheckBox);
        driver.findElement(sundayCheckBox).click();*/

    // Reusable Methods
    private void type(By locator, String value) {
        wait.waitForElement(locator);
        driver.findElement(locator).sendKeys(value);
    }

    private void click(By locator) {
        wait.waitForElement(locator);
        driver.findElement(locator).click();
    }

        // Actions
        public void enterName(String name) {
            type(nameField, name);
        }

        public void enterEmail(String email) {
            type(emailField, email);
        }

        public void enterPhone(String phone) {
            type(phoneField, phone);
        }

        public void selectGender() {
            click(femaleRadio);
        }

        public void selectDay() {
            click(sundayCheckBox);
        }


    }



