package pages;

import static utils.DriverFactory.driver;

import org.openqa.selenium.By;

import utils.DriverFactory;

public class LoginPage {

    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        DriverFactory.pause(1);
        driver.findElement(password).sendKeys(pass);
        DriverFactory.pause(1);
        driver.findElement(loginButton).click();
        DriverFactory.pause(1);
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}