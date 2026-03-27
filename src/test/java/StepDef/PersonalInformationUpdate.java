package StepDef;

import PageObject.PresaleInfoUpdateObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.HashMap;

public class PersonalInformationUpdate {
    TestSetup testSetup;
    UtilClass utilClass;
    PresaleInfoUpdateObj presaleInfoUpdateObj;

    public PersonalInformationUpdate(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.presaleInfoUpdateObj=testSetup.pom.presaleInfoUpdateObj();
        this.utilClass=testSetup.pom.utilclass();
    }

    @When("Search for the user {string} and select user by account number")
    public void searchForUserAndSelectAccountNumber(String username)  {
        presaleInfoUpdateObj.getSearch(username);
        presaleInfoUpdateObj.getAccount();

    }
    @When("Click on the Personal Information Update")
    public void clickOnPersonalInformationUpdate(){
        presaleInfoUpdateObj.getPersonaInfoButton();
    }
    @Then("Enter data into all the fields {int}")
    public void enterDataIntoAllTheFields(int row) throws IOException {
        String filepath="E:\\LMS\\Update_personal_info.xlsx";
        HashMap<String, String> exceldata= ExcelReader.readExcel(filepath,"Sheet1",row);
        String firstname=exceldata.get("First Name");
        String lastname=exceldata.get("Last Name");
        String DOB=exceldata.get("Date Of Birth");
        String fathername=exceldata.get("Father/Spouse Name");
        String qualification=exceldata.get("Highest Qualification");
        String aadhaarNumber=exceldata.get("Aadhaar Number");

        presaleInfoUpdateObj.setFirstName(firstname);
        presaleInfoUpdateObj.setLastName(lastname);
        presaleInfoUpdateObj.setMale();
        presaleInfoUpdateObj.setDob(DOB);
        presaleInfoUpdateObj.setRelationship(fathername);

        utilClass.dropdown(presaleInfoUpdateObj.getQualification(),qualification);

        presaleInfoUpdateObj.setAadhaarNumber(aadhaarNumber);


    }
    @Then("Submit the form")
    public void submitTheForm() throws InterruptedException {
        utilClass.scrolltoElement(presaleInfoUpdateObj.clickSubmitBtn());
        presaleInfoUpdateObj.clickSubmitBtn().click();

        Thread.sleep(3000);
    }

}
