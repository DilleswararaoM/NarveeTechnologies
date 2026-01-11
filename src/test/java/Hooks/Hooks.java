package Hooks;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import PageObject.PageObjectManager;
import Utils.ConfigFiles;
import Utils.TestSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	TestSetup testSetup;
	ConfigFiles config;
	public Hooks(TestSetup testSetup) {
		this.testSetup=testSetup;
	}

	@Before
	public void WebBrowser() {
		//System.setProperty("WebDriver.chrome.driver", "E:\\chromedriver.exe");
//		testSetup.driver=new ChromeDriver();
//		testSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		testSetup.driver.get("http://10.10.0.200/lms/#/employer-login");
		
		String browser=testSetup.config.getConfig("browser");
		//String baseurl=testSetup.config.getConfig("registration.url");
		
		//WebDriver driver=null;
		switch(browser.toLowerCase()) {
		case "chrome":
			System.setProperty("WebDriver.chrome.driver", "E:\\chromedriver.exe");
			testSetup.driver=new ChromeDriver();
			break;	
		case "opera":
			System.out.println("opera browser setup");
			break;
		}
		testSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//testSetup.driver.get(baseurl);

        testSetup.driver.manage().window().maximize();
		//testSetup.initializePOM();
		testSetup.pom = new PageObjectManager(testSetup.driver);

		
		
	}
	
	@After
	public void tearDown(Scenario scenario) throws ClassCastException, IOException {
		if(scenario.isFailed()) {
			testSetup.pom.utilclassobj.screenshotforfails(scenario);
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
