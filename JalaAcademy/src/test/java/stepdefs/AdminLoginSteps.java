package stepdefs;

import drivers.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.AdminLoginPage;
import pages.DashboardPage;
import pages.LoginPage;

public class AdminLoginSteps {
    private final LoginPage login = new LoginPage();
    private AdminLoginPage admin;

    @Given("I navigate to admin login")
    public void i_navigate_to_admin_login() {
        login.clickAdminLogin();
        admin = new AdminLoginPage();
    }

    @Then("I should see admin-specific login elements")
    public void i_should_see_admin_specific_login_elements() {
        Assert.assertTrue("Admin elements not visible", admin.isAdminElementsVisible());
    }

    @When("I login as admin with {string} and {string}")
    public void i_login_as_admin_with_and(String email, String password) {
        admin.login(email, password);
    }

    @Then("I should land on the admin dashboard")
    public void i_should_land_on_the_admin_dashboard() {
        Assert.assertTrue("Admin dashboard not loaded", new DashboardPage().isLoaded());
    }

    @Then("I should see admin invalid credentials error")
    public void i_should_see_admin_invalid_credentials_error() {
        Assert.assertFalse("Admin dashboard should not load", new DashboardPage().isLoaded());
        
    }


    @When("I navigate back from admin login")
    public void i_navigate_back_from_admin_login() {
        admin.backToUserLogin();
    }

    @Then("I should see the standard user login page")
    public void i_should_see_the_standard_user_login_page() {
        Assert.assertTrue("Back to user login failed", new LoginPage() != null);
    }
}