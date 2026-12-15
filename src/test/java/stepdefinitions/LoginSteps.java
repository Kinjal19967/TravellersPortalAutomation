package stepdefinitions;

import static utils.DriverFactory.driver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void userLogsIn(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("the user should see the products page")
    public void userSeesProductsPage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the user should see the error {string}")
    public void userSeesError(String expectedError) {
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }
}