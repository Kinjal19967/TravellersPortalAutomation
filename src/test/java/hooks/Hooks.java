package hooks;

import static utils.DriverFactory.driver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.openBrowser();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @After
    public void tearDown() {
    	 DriverFactory.pause(3);
        DriverFactory.closeBrowser();
    }
}