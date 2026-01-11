package StepDef;

import java.io.IOException;

import PageObject.CustomerInfoObj;
import PageObject.HRMObj;
import PageObject.Loginpage;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CustomerInfo {
	
	TestSetup testSetup;
	CustomerInfoObj customerInfoObj;
	HRMObj hrmObj;
	UtilClass utilClass;
	public Loginpage loginpage;
	public CustomerInfo(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.customerInfoObj=testSetup.pom.customerInfoObj();
		this.hrmObj=testSetup.pom.hrmobj();
		this.utilClass=testSetup.pom.utilclass();
		this.loginpage=testSetup.pom.loginpageobj();
	}
	
	@Given ("User is login into the lms")
	public void login() throws InterruptedException{
		String id= testSetup.config.prop.getProperty("username");
		loginpage.username(id);
		loginpage.LoginButton();
		loginpage.verifyOtp();
	}

	@When("User in on customerinfo module")
	public void customerhomepage() throws InterruptedException {
		Thread.sleep(2000);
		customerInfoObj.customerButton().click();;
	}
    @Then("Search for the customername {string}")
    public void searchCustomer(String name) throws IOException, InterruptedException {
    	hrmObj.Search_Name(name);
    	
    	utilClass.takeScreenShot(name);
    }
}
