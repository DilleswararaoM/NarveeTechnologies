package StepDef;

import PageObject.ApplicationObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class Application_status_review {
    TestSetup testSetup;
    ApplicationObj  applicationObj;
    UtilClass utilClass;
    public Application_status_review(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.applicationObj=testSetup.pom.applicationObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @When("Search an application to review {string}")
    public void searchAnApplicationToReview(String arg0) {
        applicationObj.getSearch(arg0);
    }

    @And("Click on the review button")
    public void clickOnTheReviewButton() {
        applicationObj.getReview();
    }

    @Then("view the application status")
    public void viewTheApplicationStatus() throws IOException {
        utilClass.takeScreenShot("Review_Loan_application");
    }
}
