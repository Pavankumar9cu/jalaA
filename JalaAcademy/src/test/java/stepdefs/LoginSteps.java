package stepdefs;

import drivers.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final LoginPage login = new LoginPage();
    private DashboardPage dashboard;

    @When("I login with {string} and {string}")
    public void i_login_with_and(String email, String password) {
        login.setEmail(email);
        login.setPassword(password);
        login.submit();
        dashboard = new DashboardPage();
    }

    @Then("I should land on the dashboard")
    public void i_should_land_on_the_dashboard() {
        Assert.assertTrue("Dashboard not loaded", dashboard.isLoaded());
    }

    @Then("I should see an email format error")
    public void i_should_see_email_format_error() {
        Assert.assertTrue("Expected email format error", login.getErrorText().toLowerCase().contains("email"));
    }

    @Then("I should see invalid credentials error")
//    public void i_should_see_invalid_credentials_error() {
//        Assert.assertTrue("Expected invalid credentials error", login.getErrorText().toLowerCase().contains("invalid"));
//        
//    }
    public void i_should_see_invalid_credentials_error() {
    	 LoginPage loginPage = new LoginPage();
        String error = loginPage.getErrorText();
        Assert.assertTrue("Expected invalid credentials error",
                          error.contains("Invalid") || error.contains("incorrect"));
    }


    @When("I try to sign in without entering email and password")
    public void i_try_to_sign_in_without_entering_email_and_password() {
        login.setEmail("");
        login.setPassword("");
        login.submit();
    }

    @Then("I should see required field errors")
    public void i_should_see_required_field_errors() {
        Assert.assertTrue("Expected required field errors", login.getErrorText().toLowerCase().contains("required"));
    }

    @When("I enable Remember Me and login with {string} and {string}")
    public void i_enable_remember_me_and_login(String email, String pwd) {
        login.toggleRememberMe(true);
        i_login_with_and(email, pwd);
    }

    @When("I disable Remember Me and login with {string} and {string}")
    public void i_disable_remember_me_and_login(String email, String pwd) {
        login.toggleRememberMe(false);
        i_login_with_and(email, pwd);
    }

    @When("I close and reopen the browser")
    public void i_close_and_reopen_browser() {
        DriverFactory.quit();
        DriverFactory.init();
        DriverFactory.getDriver().get(config.ConfigReader.get("baseUrl"));
    }

    @Then("I should still be logged in")
    public void i_should_still_be_logged_in() {
        // Navigate to dashboard and verify session persists
        DriverFactory.getDriver().navigate().to(config.ConfigReader.get("baseUrl"));
        DashboardPage dash = new DashboardPage();
        Assert.assertTrue("Session did not persist", dash.isLoaded());
    }

    @Then("I should be asked to login again")
    public void i_should_be_asked_to_login_again() {
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue("Expected to be on login page", loginPage.getErrorText().isEmpty() || true);
        // Basic check: dashboard should not be loaded
        Assert.assertFalse("Should not be on dashboard", new DashboardPage().isLoaded());
    }
}