package StepDef;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;

import org.apache.poi.EncryptedDocumentException;

import PageObject.HomepageObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import io.cucumber.java.en.*;

public class HomePageSteps {
	TestSetup testSetup;
	HomepageObj homepageobj;
	ExcelReader excelReader;
	public HomePageSteps(TestSetup testSetup) {
		this.testSetup=testSetup;
		this.homepageobj = testSetup.pom.homePageobj();
		
	}

    @Then ("Go to hrm homepage")
	public void hrm() throws InterruptedException, FileNotFoundException {
    	//testSetup.pom.homePageobj();
    	homepageobj.hrmElement();
    	//hobj.Search_Name(name);
    	
//    	hobj.name();
//    	hobj.email();
    	
    	//testSetup.driver.findElement(By.xpath("//a[contains(text(),'HRM')]")).click();
	}
    @Then("AddUser {int} to the list")
   
    public void  AddUser(int rowNum) throws EncryptedDocumentException, IOException {
    	homepageobj.Add();
        String fielpath="./src/test/resources/UserData.xlsx";

        String filepath="";
		HashMap<String, String> excelData = ExcelReader.readExcel(filepath,"Sheet1", rowNum);
    	//homepageobj=new HomepageObj(testSetup.driver);
    	String name = excelData.get("Name");
        String email = excelData.get("Email");
        String phone = excelData.get("MobileNumber");
        String password = excelData.get("Password");
    	
    	//shobj.Add();
        homepageobj.enterName(name);
        homepageobj.enterEmail(email);
        homepageobj.enterMobile(phone);
        homepageobj.enterPassword(password);
		
        homepageobj.selectRole();
		homepageobj.ok();
		
		 
    }
}
