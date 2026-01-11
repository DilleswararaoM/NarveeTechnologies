package StepDef;

import PageObject.ReceivablesObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.HashMap;

public class EMI_Summary {

    TestSetup testSetup;
    ReceivablesObj receivablesObj;
    UtilClass utilClass;

    public EMI_Summary(TestSetup testSetup){
        this.testSetup = testSetup;
        this.receivablesObj=testSetup.pom.receivablesObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @Given("User is on receivables home page")
    public void userIsOnReceivablesHomePage() throws InterruptedException {
        String id=testSetup.config.prop.getProperty("username");

        receivablesObj.username(id);
        receivablesObj.LoginButton();
        receivablesObj.verifyOtp();
        receivablesObj.getReceivablesBtn();
    }

    @When("Search a loan number {string}")
    public void searchALoanNumber(String arg0) {
        receivablesObj.getLoanSearchField(arg0);
        utilClass.actionClass();
    }

    @Then("Fill all the fields of the payment details")
    public void fillAllTheFieldsOfThePaymentDetails(String arg0) throws IOException {
        String filePath="E:\\EMI_details.xlsx";
        HashMap<String,String> map= ExcelReader.readExcel(filePath,"Sheet1",1);
        String method=map.get("Pyment Mode");
        String amount=map.get("Received Amount");
        String tno=map.get("Tax No");
        String year=map.get("Receipt Year");
        String month=map.get("Receipt Month");
        String day=map.get("Receipt Day");
        String octype=map.get("Other charges types");
        String oc=map.get("Other Charges");
        String disc=map.get("Description");

        utilClass.dropdown(receivablesObj.getPaymentMethod(),method);

        receivablesObj.getReceiveAmount(amount );
        receivablesObj.getTaxNo(tno);
        receivablesObj.getReciptDate(year,month,day);
        receivablesObj.getChargesTypes(octype);
        receivablesObj.getOtherCharges(oc);
        receivablesObj.getDiscription(disc);

        receivablesObj.clickSubmitBtn();
    }

    @And("verify the emi details")
    public void verifyTheEmiDetails() {

        receivablesObj.getMoreEMIDetailsBtn();

    }
}
