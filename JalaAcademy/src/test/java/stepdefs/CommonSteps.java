package stepdefs;

import config.ConfigReader;
import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class CommonSteps {
    @Given("the application is opened")
    public void the_application_is_opened() {
        if (DriverFactory.getDriver() == null) DriverFactory.init();
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }
}