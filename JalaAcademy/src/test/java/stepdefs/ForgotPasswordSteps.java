package stepdefs;

import drivers.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.ForgotPasswordPage;
import pages.LoginPage;

public class ForgotPasswordSteps {
    private final LoginPage login = new LoginPage();
    private ForgotPasswordPage forgot;

    @Given("I navigate to forgot password")
    public void i_navigate_to_forgot_password() {
        login.clickForgotPassword();
        forgot = new ForgotPasswordPage();
    }

    @Then("I should see the password recovery form")
    public void i_should_see_the_password_recovery_form() {
        Assert.assertTrue("Forgot password form not visible", forgot.isFormVisible());
    }

    @When("I submit reset for {string}")
    public void i_submit_reset_for(String email) {
        forgot.requestReset(email);
    }

    @Then("I should see reset confirmation message")
    public void i_should_see_reset_confirmation_message() {
        Assert.assertTrue("Reset confirmation missing", forgot.getMessage().toLowerCase().contains("sent")
                || forgot.getMessage().toLowerCase().contains("success"));
    }

    @Then("I should see user not found error")
    public void i_should_see_user_not_found_error() {
        Assert.assertTrue("User not found message missing", forgot.getMessage().toLowerCase().contains("not found")
                || forgot.getMessage().toLowerCase().contains("invalid"));
    }

    @Then("I should see email format error")
    public void i_should_see_email_format_error() {
        Assert.assertTrue("Email format error missing", forgot.getMessage().toLowerCase().contains("email"));
    }
}