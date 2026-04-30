package com.cartverse.tests;

import com.cartverse.pages.AlertsPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class AlertsTest {
    WebDriver driver;
    @Test
    public void testSimpleAlert() {

        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickAlertButton();

        String alertText = alertsPage.getAlertText();
        System.out.println("Alert Text: " + alertText);

        alertsPage.acceptAlert();
    }

    @Test
    public void testConfirmAlert() {

        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickConfirmButton();
        alertsPage.dismissAlert();
    }

    @Test
    public void testPromptAlert() {

        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickPromptButton();
        alertsPage.enterTextInAlert("Hello CartVerse!");
        alertsPage.acceptAlert();
    }
}

