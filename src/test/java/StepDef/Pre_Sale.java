package StepDef;

import PageObject.Pre_SalesObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.HashMap;

public class Pre_Sale {
    TestSetup testSetup;
    Pre_SalesObj pre_salesObj;
    UtilClass utilClass;

    public Pre_Sale(TestSetup testSetup){
        this.testSetup = testSetup;
        this.pre_salesObj=testSetup.pom.pre_salesObj();
        this.utilClass=testSetup.pom.utilclass();
    }

    @Given("User in on Login page")
    public void userInOnLoginPage() {
        String url = testSetup.config.prop.getProperty("login.utl");
        testSetup.driver.get(url);
    }
    @Given("Enter username and click on login")
    public void enter_username_and_click_on_login() throws InterruptedException {
        String id= testSetup.config.prop.getProperty("username");
        pre_salesObj.username(id);
        pre_salesObj.LoginButton();
        pre_salesObj.verifyOtp();
    }

    @When("Go to pre-sale homepage")
    public void goToPreSaleHomepage() throws InterruptedException {
    	Thread.sleep(3000);
        pre_salesObj.pre_sale();
    }

    @Then("Click on add")
    public void clickOnAdd() {
        pre_salesObj.addButton();
    }

    @And("Add Pre_Sale {int}")
    public void addPre_Sale(int row) throws IOException {

        String filepath = "E:\\Pre_sale_Data.xlsx";
        HashMap<String, String> exceldata=ExcelReader.readExcel(filepath,"Sheet1",row);
        String name=exceldata.get("First Name");
        String lasrname=exceldata.get("Last Name");
        String email=exceldata.get("Email");
        String phone=exceldata.get("Mobile");
        String address=exceldata.get("Location");
        String amount=exceldata.get("Loan Required");
        String job=exceldata.get("Occupation");


        pre_salesObj.firstName(name);
        pre_salesObj.lastName(lasrname);
        pre_salesObj.email(email);
        pre_salesObj.mobile(phone);
        pre_salesObj.location(address);
        pre_salesObj.loanRequired(amount);
        pre_salesObj.occupation(job);

        //utilClass.scrolltoElement(pre_salesObj.submit());
        utilClass.elementvisibility(pre_salesObj.submit());
        pre_salesObj.submit().click();

    }

    @And("Search for the {string} data with")
    public void searchForTheDataWith(String arg) {
        pre_salesObj.searchBox(arg);
    }

    @Then("Show the results")
    public void showTheResults() throws IOException {
        String name="Pre_Sale_Search_Result";
        utilClass.takeScreenShot(name);
    }
}
