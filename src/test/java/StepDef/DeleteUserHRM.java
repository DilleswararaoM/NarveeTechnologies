package StepDef;

import org.openqa.selenium.WebDriver;

import PageObject.HRMObj;
import PageObject.HomepageObj;
import Utils.TestSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.NoSuchElementException;

public class DeleteUserHRM {
	TestSetup testSetup;
	HomepageObj homepageObj;
	HRMObj hrmObj;
	public DeleteUserHRM(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.homepageObj=testSetup.pom.homePageobj();
		this.hrmObj=testSetup.pom.hrmobj();
	}
	@When ("Search for the {string}")
	public void searchForDelete(String username) throws InterruptedException {
		Thread.sleep(5000);
		
		homepageObj.Search_Name(username);
        System.out.println("Name is entered successfully");
		
	}
    @When ("click on the user")
    public void selectUser() throws InterruptedException {

			Thread.sleep(5000);
        System.out.println("Clicking is done ");
            if(hrmObj.getName().isDisplayed()) {
                hrmObj.getName().click();
                System.out.println("Clicking is done successfully");
            }else{
                System.out.println("Name is not displayed");
                throw new TypeNotPresentException("name",new NoSuchElementException("Element 'name' not present on page"));
            }
    }
    @Then ("Click on delete")
    public void delete() {
    	hrmObj.deleteButton();
    	hrmObj.confirm();
       String delName= hrmObj.getName().getText();
        List<WebElement> del = hrmObj.getDelUser();
        for(WebElement e: del){
            if(!e.equals(delName)){
                String actual=e.getText();
                throw new IllegalArgumentException("Expected name"+ delName + " but " +actual);
            }
        }
    }
}
