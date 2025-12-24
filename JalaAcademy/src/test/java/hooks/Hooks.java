package hooks;

import config.ConfigReader;
import drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;

public class Hooks {
	@Before
	public void setup() {
		DriverFactory.init();
		DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
	}

	@After
	public void teardown(Scenario scenario) {
		try {
			if (scenario.isFailed()) {
				byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
				scenario.attach(screenshot, "image/png", "Failure Screenshot");
			}
		} finally {
			DriverFactory.quit();
		}
	}
}