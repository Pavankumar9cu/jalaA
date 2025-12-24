
package pages;

import drivers.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPage {
	@FindBy(css = "form")
	private WebElement form;
	@FindBy(id = "Email")
	private WebElement emailInput;
	@FindBy(xpath = "//button[@type=\"button\"]")
	private WebElement submitBtn;
	@FindBy(xpath = "//div[@id=\"toast-container\"]")
	private WebElement messageBox;

	public ForgotPasswordPage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}

	public boolean isFormVisible() {
		try {
			return form.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void requestReset(String email) {
		emailInput.clear();
		emailInput.sendKeys(email);
		submitBtn.click();
	}

	public String getMessage() {
		try {
			return messageBox.getText().trim();
		} catch (Exception e) {
			return "";
		}
	}
}