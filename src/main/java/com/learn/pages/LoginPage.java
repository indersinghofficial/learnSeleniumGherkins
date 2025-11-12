package com.learn.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // By Locators
    By usernameField = By.xpath("//input[@name='username']");
    By passwordField = By.xpath("//input[@name='password']");
    By loginButton = By.xpath("//button[@type='submit']");
    By errorMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
    By usernameRequired = By.xpath("(//span[text()='Required'])[1]");
    By passwordRequired = By.xpath("(//span[text()='Required'])[2]");


    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page Actions
    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isUsernameRequiredDisplayed() {
        return driver.findElement(usernameRequired).isDisplayed();
    }

    public boolean isPasswordRequiredDisplayed() {
        return driver.findElement(passwordRequired).isDisplayed();
    }
}
