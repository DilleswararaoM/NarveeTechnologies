package StepDef;

import PageObject.EditNBFCObj;
import Utils.TestSetup;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DeleteNBFC {
    TestSetup testSetup;
    EditNBFCObj editNBFCObj;

    public DeleteNBFC(TestSetup testSetup){
        this.testSetup=testSetup;
        this.editNBFCObj=testSetup.pom.editNBFCObj();
    }
    @When("Search for a company and delete")
    public void searchForACompanyAndDelete() {
        editNBFCObj.searchNBFC(" ");
        editNBFCObj.getDelete();
        editNBFCObj.getYes();
    }

    @Then("verify the deleted company is present in the list")
    public void verifyTheDeletedCompanyIsPresentInTheList() {

    }
}
