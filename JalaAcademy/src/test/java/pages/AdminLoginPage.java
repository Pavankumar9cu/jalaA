package pages;

import drivers.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminLoginPage {
	@FindBy(id = "UserName")
	private WebElement emailInput;
	@FindBy(id = "Password")
	private WebElement passwordInput;
	@FindBy(id = "btnLogin")
	private WebElement signInBtn;
	@FindBy(xpath = "//h1[text()='Welcome to JALA Academy']")
	private WebElement header;
	@FindBy(xpath="//a[@class='text-center']")
	private WebElement userLoginLink;

	public AdminLoginPage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}

	public boolean isAdminElementsVisible() {
		try {
			return header.isDisplayed() && signInBtn.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void login(String email, String pwd) {
		emailInput.clear();
		emailInput.sendKeys(email);
		passwordInput.clear();
		passwordInput.sendKeys(pwd);
		signInBtn.click();
	}

	public void backToUserLogin() {
		userLoginLink.click();
	}
}