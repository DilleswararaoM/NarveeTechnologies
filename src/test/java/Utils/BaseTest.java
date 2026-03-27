package Utils;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

	public WebDriver driver;

	public BaseTest(WebDriver driver) {
		this.driver = driver;
	}

	public WebDriver WebDriverManager() {
		if (driver == null) {
			System.setProperty("webDriver.chrome.driver", "E:\\chromedriver");
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			//driver.get("http://10.10.0.200/lms/#/employer-login");
		}
		return driver;
	}

}
