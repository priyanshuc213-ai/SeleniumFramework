package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage {

    private WebDriver driver;

    // Locators
    private By pageHeading = By.cssSelector("h1.title");

    // Constructor
    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public String getHeadingText() {
        return driver.findElement(pageHeading).getText();
    }
}