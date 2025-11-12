package stepDefinitions;

import com.learn.utilsCore.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.BaseSteps;
import utils.ConfigReader;

public class LoginSteps extends BaseSteps {
    @Given("user is on OrangeHRM login page")
    public void user_is_on_orangehrm_login_page() {
        String url = ConfigReader.getProperty("baseUrl");
        DriverFactory.getDriver().get(url);
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("an error message {string} should be displayed")
    public void an_error_message_should_be_displayed(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals("Error message mismatch!", expectedMessage, actualMessage);
    }

    @When("user clicks on login button")
    public void userClicksOnLoginButton() {
        loginPage.clickLogin();
    }

    @Then("username required message is displayed")
    public void usernameRequiredMessageIsDisplayed() {
        // Validate "Required" messages are shown
        boolean usernameRequired = loginPage.isUsernameRequiredDisplayed();
        Assert.assertTrue( "Username required message should be displayed",usernameRequired);
    }

    @And("password required message is displayed")
    public void passwordRequiredMessageIsDisplayed() {
        boolean passwordRequired = loginPage.isPasswordRequiredDisplayed();
        Assert.assertTrue("Password required message should be displayed",passwordRequired);
    }
}
