package com.cartverse.pages;

import com.cartverse.utils.WaitUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage {
    //🧠 Step 1: What is an Alert?
    //👉 An alert is a popup that appears from the browser (not part of HTML DOM)
    //Types:
    //Simple Alert → OK button
    //Confirmation Alert → OK / Cancel
    //Prompt Alert → Input + OK
    //🎯 Interview Answer
    //Alerts are browser-level popups handled using the switchTo().alert() method in Selenium.

    WebDriver driver;
    WaitUtil wait;

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);
    }

    //Locators
    private By alertButton = By.id("alertBtn");
    private By confirmButton = By.id("confirmBtn");
    private By promptButton = By.id("promptBtn");

    // Actions
    public void clickAlertButton() {
        wait.waitForElement(alertButton);
        driver.findElement(alertButton).click();
    }

    public void clickConfirmButton() {
        wait.waitForElement(confirmButton);
        driver.findElement(confirmButton).click();
    }

    public void clickPromptButton() {
        wait.waitForElement(promptButton);
        driver.findElement(promptButton).click();
    }

    // Alert Handling
    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public String getAlertText() {
        Alert alert = driver.switchTo().alert();
        return alert.getText();
    }

    public void enterTextInAlert(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
    }
}
