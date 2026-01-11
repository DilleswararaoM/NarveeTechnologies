package StepDef;

import PageObject.RolesObj;
import Utils.TestSetup;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddRole {
    TestSetup testSetup;
    RolesObj rolesObj;
    public AddRole(TestSetup testSetup)
    {
        this.testSetup=testSetup;
        this.rolesObj=testSetup.pom.rolesObj();
    }

    @When("user click on add")
    public void userClickOnAdd() {
        rolesObj.getAdd();
    }

    @Then("Fill all fields {string} {string}")
    public void fillAllFields(String name,String disc) {

        rolesObj.getRolename(name);
        rolesObj.getDescription(disc);
        rolesObj.getCreate();
    }
}
