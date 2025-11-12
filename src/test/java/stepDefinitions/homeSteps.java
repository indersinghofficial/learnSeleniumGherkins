package stepDefinitions;

import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.BaseSteps;

public class homeSteps extends BaseSteps {
    @When("Dashboard element is displayed on screen")
    public void user_enters_username_and_password() {
        String headerText = homePage.getDashboardHeader();
        System.out.println("Dashboard Header: " + headerText);
        Assert.assertEquals(headerText,"Dashboard");
    }
}
