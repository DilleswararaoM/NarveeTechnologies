package StepDef;

import PageObject.ApplicationObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class Loan_Application {
    TestSetup testSetup;
    ApplicationObj applicationObj;
    UtilClass utilClass;
    public Loan_Application(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.applicationObj =testSetup.pom.applicationObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @Given("User is on the loans page")
    public void userIsOnTheLoansPage() throws InterruptedException {
        //String id=testSetup.config.prop.getProperty("username");
        String url = testSetup.config.prop.getProperty("login.utl");
        testSetup.driver.get(url);
        String username=testSetup.config.prop.getProperty("username");
        applicationObj.username(username);
        applicationObj.LoginButton();
        applicationObj.verifyOtp();
        applicationObj.getLoans();


    }

    @Given("Click on application")
    public void clickOnApplication() {
        applicationObj.getApplication();
    }

    @When("Search for the reference details")
    public void searchForTheReferenceDetails(String id) {
        applicationObj.getSearch(id);
    }

    @Then("Verify the review by screenshot")
    public void verifyTheReviewByScreenshot() throws IOException {
        utilClass.takeScreenShot("Review_Loan_status ");
    }
}
