package stepdefs;

import config.ConfigReader;
import drivers.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginPage;

public class SessionSteps {
    private final WebDriver driver = DriverFactory.getDriver();

    @Given("I am logged in with {string} and {string}")
    public void i_am_logged_in_with(String email, String password) {
        driver.get(ConfigReader.get("baseUrl"));
        LoginPage login = new LoginPage();
        login.setEmail(email);
        login.setPassword(password);
        login.submit();
        Assert.assertTrue("Login failed", new DashboardPage().isLoaded());
    }

    @When("I logout")
    public void i_logout() {
        new DashboardPage().logout();
    }

    @Then("I should be redirected to login")
    public void i_should_be_redirected_to_login() {
        Assert.assertFalse("Dashboard should not be visible", new DashboardPage().isLoaded());
    }

    @Then("accessing dashboard URL should prompt for login")
    public void accessing_dashboard_url_should_prompt_for_login() {
        driver.navigate().to(ConfigReader.get("baseUrl"));
        Assert.assertFalse("Should not access dashboard after logout", new DashboardPage().isLoaded());
    }

    @When("I use browser back")
    public void i_use_browser_back() { driver.navigate().back(); }

    @Then("I should not see authenticated pages")
    public void i_should_not_see_authenticated_pages() {
        Assert.assertFalse("Authenticated page visible after logout", new DashboardPage().isLoaded());
    }

    @When("I open a new tab with dashboard")
    public void i_open_a_new_tab_with_dashboard() {
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
        driver.get(ConfigReader.get("baseUrl"));
    }

    @Then("the session should be shared")
    public void the_session_should_be_shared() {
        Assert.assertTrue("Session not shared across tabs", new DashboardPage().isLoaded());
    }

    @Then("after logout, both tabs require login")
    public void after_logout_both_tabs_require_login() {
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            driver.navigate().to(ConfigReader.get("baseUrl"));
            Assert.assertFalse("Dashboard should be inaccessible", new DashboardPage().isLoaded());
        }
    }

    @When("I wait for session timeout")
    public void i_wait_for_session_timeout() throws InterruptedException {
        Thread.sleep(60_000); // adjust if actual timeout differs
        driver.navigate().refresh();
    }

    @Then("I should be prompted to login on action")
    public void i_should_be_prompted_to_login_on_action() {
        Assert.assertFalse("Expected timeout", new DashboardPage().isLoaded());
    }
}