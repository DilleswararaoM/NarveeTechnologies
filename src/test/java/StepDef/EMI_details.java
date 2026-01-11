package StepDef;

import PageObject.ReceivablesObj;
import Utils.TestSetup;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EMI_details {
    TestSetup testSetup;
    ReceivablesObj receivablesObj;
    public EMI_details(TestSetup testSetup){
        this.testSetup = testSetup;
        this.receivablesObj=testSetup.pom.receivablesObj();
    }
    @When("search for the loan number")
    public void searchForTheLoanNumber(String string) {
        receivablesObj.getLoanSearchField(string);
        //receivablesObj.getMoreEMIDetailsBtn();
    }

    @Then("click on the more emi's")
    public void clickOnTheMoreEmiS() {

    }
}
