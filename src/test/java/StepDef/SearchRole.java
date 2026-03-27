package StepDef;

import PageObject.RolesObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class SearchRole {

    TestSetup testSetup;
    RolesObj rolesObj;
    UtilClass utilClass;
    public SearchRole(TestSetup testSetup){
        this.testSetup=testSetup;
        this.utilClass=testSetup.pom.utilclass();
        this.rolesObj=testSetup.pom.rolesObj();
    }
    @Given("User is on lms login page")
    public void rolesloginPage() throws InterruptedException {
        String url = testSetup.config.prop.getProperty("login.utl");
        testSetup.driver.get(url);
        String id=testSetup.config.prop.getProperty("username");
        rolesObj.username(id);
        rolesObj.LoginButton();
        rolesObj.verifyOtp();
    }

    @Given("Go to the roles home page")
    public void goToTheRolesHomePage() {
        rolesObj.getRole();

    }
    @When("Search for {string}")
    public void searchForRole  (String search) {

        rolesObj.getSearch(search);
    }
    @Then("take screenshot to validate")
    public void takeScreenshotToValidate() throws IOException {
        String name="Search_Results";
        utilClass.takeScreenShot(name);
    }
}
