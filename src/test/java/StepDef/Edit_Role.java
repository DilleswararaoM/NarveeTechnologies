package StepDef;


import PageObject.RolesObj;
import Utils.TestSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Edit_Role {
  TestSetup testSetup;
  RolesObj rolesObj;

  public  Edit_Role(TestSetup testSetup) {
    this.testSetup=testSetup;
    this.rolesObj=testSetup.pom.rolesObj();
  }
    @When("^Search for role (.+)$")
    public void searchForRole(String roleName) throws Throwable {

      rolesObj.getSearch(roleName);
    }
    @When("click on the role and Edit")
    public void clickOnTheRoleAndEdit() throws Throwable {

      rolesObj.getResultName();
      rolesObj.getEdit();
    }
    @Then("Enter the role {string} and description {string}")
    public void enterTheRole(String roleName, String disc) throws Throwable {
      rolesObj.getRolename(roleName);
      rolesObj.getDescription(disc);
      rolesObj.getCreate();
    }
}
