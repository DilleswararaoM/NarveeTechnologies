package StepDef;

import PageObject.Add_NBFCObj;
import PageObject.Loginpage;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;
import java.util.HashMap;

public class Add_NBFC {
    TestSetup testSetup;
    Loginpage loginpage;
    Add_NBFCObj add_NBFCObj;
    UtilClass utilClass;

    public Add_NBFC(TestSetup testSetup) {
        this.testSetup = testSetup;
//        this.testSetup.config = testSetup.config;
//        this.loginpage=testSetup.pom.loginpageobj();
//        this.add_NBFCObj=testSetup.pom.add_NBFCObj();
//        this.utilClass=testSetup.pom.utilclass();
    }

    @Given("User is on NBFC home page")
    public void userIsOnNBFCHomePage() throws InterruptedException {

//        String id= testSetup.config.prop.getProperty("username");
//        //this.loginpage = testSetup.pom.loginpageobj();
//        loginpage.username(id);
//        loginpage.LoginButton();
//        loginpage.verifyOtp();
//
//        add_NBFCObj.getNBFCBtn();

    }

    @When("Add NBFC")
    public void addNBFC() {
        add_NBFCObj.getAddNBFCBtn();
    }

    @Then("Enter All Details required")
    public void enterAllDetailsRequired() throws IOException {
        String filepath="E:/LMS/NBFC_UserData.xlsx";
        HashMap<String, String> excel= ExcelReader.readExcel(filepath, "Sheet1", 2);
        String NBFC_Name= excel.get("NBFCName");
        String regionalOffice= excel.get("Regional Office");
        String classification= excel.get("Classification");
        String Corporate_Identification_Number=excel.get("Corporate Identification Number");
        String address=excel.get("Address");
        String email=excel.get("Email");
        String products=excel.get("Products");
        String partners=excel.get("Partners");
        String typeOfOrganisation=excel.get("Type Of Organisation");
        String layer=excel.get("Layer");

        add_NBFCObj.getCompanyName(NBFC_Name);
        add_NBFCObj.getRegOffice(regionalOffice);
        add_NBFCObj.getClassification(classification);
        add_NBFCObj.getCorporateID(Corporate_Identification_Number);
        add_NBFCObj.getAddress(address);
        add_NBFCObj.getEmail(email);
        add_NBFCObj.getProducts(products);
        add_NBFCObj.getPartners(partners);
        add_NBFCObj.getTypeOfOrganization(typeOfOrganisation);

        utilClass.dropdown(add_NBFCObj.getLayer(),layer);


        //add_NBFCObj.getCancle();
        add_NBFCObj.getSubmit();
    }


    @And("Verify the use is added")
    public void verifyTheUseIsAdded() throws IOException {
        String filepath="E:\\LMS\\NBFC_UserData";
        HashMap<String, String> excel= ExcelReader.readExcel(filepath, "Sheet1", 3);
        String name=excel.get("NBFCName");


        String actual=add_NBFCObj.name().getText();
        Assert.assertEquals(name,actual);
    }
}
