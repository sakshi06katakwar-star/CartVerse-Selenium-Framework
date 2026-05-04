package com.cartverse.tests;
//1st of all
//1. FormTest starts
//2. Inherits BaseTest → browser launches
//3. Calls methods from page
//4. Actions performed on UI

import com.cartverse.base.BaseTest;
import com.cartverse.pages.FormPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTest extends BaseTest {
    @Test
    public void fillFormTest(){

        FormPage formPage = new FormPage(driver);

        formPage.enterName("Sakshi");
        formPage.enterEmail("sakshi@test.com");
        formPage.enterPhone("9875648329");
        formPage.selectGender();
        formPage.selectDay();

        // ✅ Assertion added HERE
      //  Assert.assertEquals(formPage.enterName(), "Sakshi");
    }
        
    }

//🧠 Why Inside tests Package?
//
//👉 Framework separation:
//
//Layer	         Purpose
//pages	     Page logic (locators + actions)
//tests	     Test scenarios
//base	     Setup/teardown
//utils	     Helpers
//🎯 Interview Answer
//
//I keep test classes in a separate tests package to maintain separation between test logic and
// page object logic, following clean architecture principles.
