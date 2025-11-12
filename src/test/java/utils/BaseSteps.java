package utils;

import com.learn.pages.HomePage;
import com.learn.pages.LoginPage;
import com.learn.utilsCore.DriverFactory;

public class BaseSteps {

    protected LoginPage loginPage;
    protected HomePage homePage;

    public BaseSteps() {
        // Initialize Page Objects after driver is created
        if (DriverFactory.getDriver() != null) {
            loginPage = new LoginPage(DriverFactory.getDriver());
            homePage = new HomePage(DriverFactory.getDriver());
        }
    }
}