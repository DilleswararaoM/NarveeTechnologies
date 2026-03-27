package StepDef;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObject.Loginpage;
import Utils.TestSetup;
import io.cucumber.java.en.*;

public class LoginSteps {
	WebDriver driver;
	Loginpage loginpage;
	TestSetup testSetup;
	public LoginSteps(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.loginpage=testSetup.pom.loginpageobj();
	} 
	
	
	
	@Given("Employee on the login page")
	public void employee_on_the_login_page() {
//		System.setProperty("WebDriver.chrome.driver", "E:\\chromedriver.exe");
//		testSetup.driver=new ChromeDriver();
//		testSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		testSetup.driver.get("http://10.10.0.200/lms/#/employer-login");

        String url = testSetup.config.prop.getProperty("login.utl");
        testSetup.driver.get(url);

	}
	@When("User Enter the username")
	public void user_Credentials() throws InterruptedException{
		//this.loginpage = testSetup.pom.loginpageobj();
		String id= testSetup.config.prop.getProperty("username");
		loginpage.username(id);
		loginpage.LoginButton();
		loginpage.verifyOtp();	
		//WebElement search = testSetup.driver.findElement(By.id("email"));
//		Thread.sleep(2000);
//		search.click();
//		search.sendKeys(email);
		
	}
//	@Then("Verify the login done")
//	public void verify_Login() {
//		
//		String url = testSetup.driver.getCurrentUrl();
//		if(url.contains("employer-dashboard")) {
//			System.out.println("Test Pass");
//		}
//	}
}
