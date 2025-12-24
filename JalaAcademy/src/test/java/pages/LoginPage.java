package pages;

import drivers.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
	@FindBy(id = "UserName")
	private WebElement emailInput;
	@FindBy(id = "Password")
	private WebElement passwordInput;
	@FindBy(id = "RememberMe")
	private WebElement rememberMe;
	@FindBy(id = "btnLogin")
	private WebElement signInBtn;
	@FindBy(linkText = "Forgot Password")
	private WebElement forgotPasswordLink;
	@FindBy(xpath = "//a[@class='text-center']")
	private WebElement adminLoginLink;
	@FindBy(xpath = "//div[@id=\"toast-container\"]")
	private WebElement errorBox;

	public LoginPage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}

	public void setEmail(String email) {
		emailInput.clear();
		emailInput.sendKeys(email);
	}

	public void setPassword(String pwd) {
		passwordInput.clear();
		passwordInput.sendKeys(pwd);
	}

	public void toggleRememberMe(boolean on) {
		if (rememberMe.isSelected() != on)
			rememberMe.click();
	}

	public void submit() {
		signInBtn.click();
	}

	public void clickForgotPassword() {
		forgotPasswordLink.click();
	}

	public void clickAdminLogin() {
		adminLoginLink.click();
	}

	public String getErrorText() {
		try {
			return errorBox.getText().trim();
		} catch (Exception e) {
			return "";
		}
	}
	public void clickLogin() {
	    DriverFactory.getWait().until(ExpectedConditions.elementToBeClickable(signInBtn));
	    signInBtn.click();
	}

	public String getErrorText1() {
	    DriverFactory.getWait().until(ExpectedConditions.visibilityOf(errorBox));
	    return errorBox.getText();
	}
}