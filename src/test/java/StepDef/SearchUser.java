//package StepDef;
//
//import java.io.File;
//import java.io.IOException;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//
//import PageObject.HomepageObj;
//import PageObject.SearchUserObj;
//import Utils.TestSetup;
//import Utils.UtilClass;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class SearchUser {
//	public TestSetup testSetup;
//	SearchUserObj searchuserobj;
//	UtilClass utilclassobj;
//	public HomepageObj homepageObj;
//	public SearchUser(TestSetup testSetup) {
//		this.testSetup=testSetup;
//
//		this.homepageObj=testSetup.pom.homePageobj();
//		this.searchuserobj=testSetup.pom.searchuserobj();
//		this.utilclassobj=testSetup.pom.utilclass();
//	}
//	@When("User is search for the existing user {string}")
//	public void user_is_search_for_the_existing_user(String name) throws InterruptedException {
//
//		homepageObj.hrmElement();
//		searchuserobj.search(name);
//	}
//
//	@Then("Take screenshot of the result")
//	public void take_screenshot_of_the_result() throws IOException {
//
//		//searchuserobj.dropd();
//		utilclassobj.takeScreenShot();
//		
//	}
//	
//}
