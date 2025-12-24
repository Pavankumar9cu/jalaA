package drivers;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DriverFactory {
	private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	private static final ThreadLocal<WebDriverWait> tlWait = new ThreadLocal<>();

	public static void init() {
		String browser = ConfigReader.get("browser");
		boolean headless = ConfigReader.getBool("headless");
		int explicitWait = ConfigReader.getInt("explicitWait");

		if ("chrome".equalsIgnoreCase(browser)) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			if (headless)
				options.addArguments("--headless=new");
			options.addArguments("--start-maximized");
			tlDriver.set(new ChromeDriver(options));
		} else {
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}

		tlWait.set(new WebDriverWait(getDriver(), Duration.ofSeconds(explicitWait)));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicitWait")));
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static WebDriverWait getWait() {
		return tlWait.get();
	}

	public static void quit() {
		WebDriver driver = tlDriver.get();
		if (driver != null) {
			driver.quit();
			tlDriver.remove();
			tlWait.remove();
		}
	}
}