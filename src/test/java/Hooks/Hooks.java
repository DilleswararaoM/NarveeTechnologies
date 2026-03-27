package Hooks;

import java.io.IOException;
import java.sql.DriverManager;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import PageObject.PageObjectManager;
import Utils.ConfigFiles;
import Utils.TestSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	TestSetup testSetup;
	ConfigFiles config;
    DriverManager driverManager;
	public Hooks(TestSetup testSetup) {
		this.testSetup=testSetup;
	}

	@Before
	public void WebBrowser() {
		//System.setProperty("WebDriver.chrome.driver", "E:\\chromedriver.exe");
//		testSetup.driver=new ChromeDriver();
//		testSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		testSetup.driver.get("http://10.10.0.200/lms/#/employer-login");

        System.setProperty("webdriver.chrome.driver", "D:/Users/DELL/Downloads/chromedriver-win64/chromedriver.exe");
		String browser=testSetup.config.getConfig("browser");
		//String baseurl=testSetup.config.getConfig("registration.url");
		
		WebDriver driver=null;
		switch(browser.toLowerCase()) {
		case "chrome":
            WebDriverManager.chromedriver().setup(); // auto-downloads matching driver
            testSetup.driver = new ChromeDriver();
			break;	
		case "opera":
			System.out.println("opera browser setup");
			break;
            default:
                throw new RuntimeException("Browser not supported: " + browser);
		}
		testSetup.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//testSetup.driver.get(baseurl);

        testSetup.driver.manage().window().maximize();
		//testSetup.initializePOM();
        //DriverManager.setDriver(null);
		testSetup.pom = new PageObjectManager(testSetup.driver);

		
		
	}
	
	@After
	public void tearDown(Scenario scenario) throws ClassCastException, IOException {
//		if(scenario.isFailed()) {
//			testSetup.pom.utilclassobj.screenshotforfails(scenario);
//		}

        //adding screen shot to extent report
        if (scenario.isFailed() && testSetup.driver != null) {

            byte[] screenshot = ((TakesScreenshot) testSetup.driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName().replaceAll("\\s","_"));
        }
		
		if(testSetup.driver!=null) {
			testSetup.driver.quit();
		}
	}
//	public void setBrowser() {
//		String browserName=config.prop.getProperty("browser").toLowerCase();
//		String baseurl=config.prop.getProperty("base.url");
//		if(browserName.equalsIgnoreCase("chrome")) {
//			testSetup.driver=new ChromeDriver();
//		}else {
//			throw new IllegalArgumentException("browser name is not correct");
//		}
//		testSetup.driver.get(baseurl);
//	
//	}

//	public Hooks() {
//		super();
//		//TODO Auto-generated constructor stub
//	}
}
