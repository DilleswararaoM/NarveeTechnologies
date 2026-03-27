package StepDef;

import PageObject.Physical_Verification;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PhysicalVerification {
    TestSetup testSetup;
    Physical_Verification physical_verification;
    UtilClass  utilClass;

    public PhysicalVerification(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.physical_verification=testSetup.pom.physical_verification();
        this.utilClass=testSetup.pom.utilclass();
    }
    @When("Click on Physical verification and enter the application number")
    public void clickOnPhysicalVeificationAndEnterTheApplicationNumber() throws InterruptedException {
    Thread.sleep(2000);
        physical_verification.clickOnPhysicalVerificationBtn();
        physical_verification.clickOnSearchBtn("BEACON0223");
    }

    @Then("Upload the document and click on Accept")
    public void uploadTheDocumentAndClickOnAccept() {
        physical_verification.clickOnUploadBtn();
        physical_verification.uploadFile("E:\\Docu-vault\\Screenshot 2025-12-19 125602.png");
        physical_verification.submitUpload();
        //physical_verification.clickOnAcceptBtn();
    }
}
