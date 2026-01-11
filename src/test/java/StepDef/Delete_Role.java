package StepDef;

import PageObject.RolesObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class Delete_Role {
    TestSetup testSetup;
    RolesObj rolesObj;
    UtilClass utilClass;

    public Delete_Role(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.rolesObj=testSetup.pom.rolesObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @When("Search for the role {string} to delete")
    public void searchForTheRoleToDelete(String arg0) {
        rolesObj.getSearch(arg0);
    }

    @When("Click on the role to delete")
    public void clickOnTheRoleToDelete() {
        rolesObj.getResultName();
    }

    @Then("Click on delete to remove role")
    public void clickOnDeleteToRemoveRole() throws IOException {
        rolesObj.getDeletebtn();

        utilClass.takeScreenShot("Role_Deleted");
    }
}
