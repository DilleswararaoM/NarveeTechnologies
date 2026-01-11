package StepDef;

import PageObject.AddChequeObj;
import Utils.TestSetup;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Add_Cheque {
    TestSetup testSetup;
    AddChequeObj addChequeObj;

    public Add_Cheque(TestSetup testSetup)
    {
        this.testSetup=testSetup;
        this.addChequeObj=testSetup.pom.addChequeObj();

    }
    @When("Go to Cheque Deposit module")
    public void goToChequeDepositModule() {

        addChequeObj.getChequeDeposit();
    }

    @When("Click on add Cheque")
    public void clickOnAddCheque() {
        addChequeObj.getAddBtn();
    }

    @Then("Select loan {string}")
    public void selectLoan(String loanNumber) {
        addChequeObj.getSelectLoan(loanNumber);
    }

    @Then("Fill the cheque details")
    public void fillTheChequeDetails() {
        addChequeObj.getChequeNumber(null);
        addChequeObj.getPostingDate(null, null, null);
        addChequeObj.getAmount(null);
        addChequeObj.getRemarks(null);
        addChequeObj.getSubmitBtn();
    }
}
