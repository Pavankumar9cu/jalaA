
package pages;

import drivers.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	@FindBy(xpath = "//nav[@class=\"navbar navbar-static-top\"]")
	private WebElement navBar;
	@FindBy(linkText = "Logout")
	private WebElement logoutLink;

	public DashboardPage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}

	public boolean isLoaded() {
		try {
			return navBar.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void logout() {
		logoutLink.click();
	}
}