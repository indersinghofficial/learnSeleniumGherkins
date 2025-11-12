package com.learn.pages;

import com.learn.utilsCore.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    private By dashboardHeader = By.tagName("h6");

    public HomePage(WebDriver driver) {
        this.driver = DriverFactory.getDriver();
    }

    public String getDashboardHeader() {
        return driver.findElement(dashboardHeader).getText();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
