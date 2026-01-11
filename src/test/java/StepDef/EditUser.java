package StepDef;

import org.openqa.selenium.WebElement;

import PageObject.HRMObj;
import PageObject.HomepageObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EditUser {
	
	TestSetup testSetup;
	HRMObj hrmObj;
	UtilClass utilClass;
	HomepageObj homepageObj;
	public EditUser(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.hrmObj=testSetup.pom.hrmobj();
		this.homepageObj=testSetup.pom.homePageobj();
		this.utilClass=testSetup.pom.utilclass();
	}

	@When ("User search for {string}")
	public void searchforuser(String name) throws InterruptedException {
		hrmObj.Search_Name(name);
		
	}
	
	 @Then ("Edit the name with {string}")
	 public void editUserName(String newname) {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		// utilClass.elementvisibility(null);
			hrmObj.getName().click();
			WebElement editBtn = utilClass.waitforelement(hrmObj.editbutton, 10, 500);
			editBtn.click();
			homepageObj.enterName(newname);
			hrmObj.updatebutton();

		}
}
