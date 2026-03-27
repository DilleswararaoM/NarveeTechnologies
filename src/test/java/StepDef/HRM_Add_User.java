package StepDef;

import java.io.FileNotFoundException;

import Utils.DataMismatchException;
import org.openqa.selenium.WebDriver;

import PageObject.HRMObj;
import PageObject.HomepageObj;
import PageObject.Loginpage;
//import PageObject.SearchUserObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HRM_Add_User {
	
	WebDriver driver;
	TestSetup testSetup;
	//public HomepageObj homepageObj;
	private Loginpage loginpage;
	public HomepageObj homepageobj;
	//private SearchUserObj searchuserobj;
	private HomepageObj homepageObj;
	private HRMObj hrmobj;
	private UtilClass utilclassobj;

	public HRM_Add_User(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.loginpage=testSetup.pom.loginpageobj();
		this.homepageobj=testSetup.pom.homePageobj();
		//this.searchuserobj=testSetup.pom.searchuserobj();
		this.hrmobj=testSetup.pom.hrmobj();
		this.utilclassobj=testSetup.pom.utilclass();
	}

	@Given("User is Login to the application with email")
	public void applicationLogin() throws InterruptedException {
        String url = testSetup.config.prop.getProperty("login.utl");
        testSetup.driver.get(url);
		String id= testSetup.config.prop.getProperty("username");
		//this.loginpage = testSetup.pom.loginpageobj();
		loginpage.username(id);
		loginpage.LoginButton();
		loginpage.verifyOtp();
//		LoginSteps loginsteps=new LoginSteps(testSetup);
//		loginsteps.user_Credentials(name);
	}
	
	 @And("Go to the HRM Module")
	 public void gotoHRM() throws InterruptedException {
		 
		 hrmobj.hrmElement();
	 }
	 
	 @When("Add User to the HRM using {string}, {string}, {string}, {string}, {string}")
	 public void addUser(String name, String email,String location, String mobile, String password) throws FileNotFoundException {
		 hrmobj.Add();

		 hrmobj.enterName(name);
		 hrmobj.enterEmail(email);
         hrmobj.getLocation(location);
		 hrmobj.enterMobile(mobile);
		 hrmobj.enterPassword(password);
			
		 hrmobj.selectRole();
		 hrmobj.ok();
	 }
	 
	 @Then ("Search for the user {string} and verify the user")
	 public void searchUser(String name) throws InterruptedException {
		 

		 //hrmobj.hrmElement();
		 Thread.sleep(3000);
			hrmobj.Search_Name(name);
         Thread.sleep(3000);
            String expectedName=hrmobj.getName().getText();
            if(!expectedName.equals(name)){
                throw new DataMismatchException(name, expectedName);
            }

			
	 }
//	 @And(" Verify the user {string} ")
//	 public void verifyuser(String name) throws InterruptedException {
//		 //homepageObj.hrmElement();
//			//searchuserobj.search(name);
//		 hrmobj.addedname();
//	 }
	    
	    
	  
	    
	    
	    
}
