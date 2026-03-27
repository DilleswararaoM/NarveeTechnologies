package StepDef;

import static org.testng.Assert.assertEquals;

import PageObject.CustomerLoginObj;
import Utils.TestSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class InvalidEmail {
    TestSetup testSetup;
    CustomerLoginObj customerLoginObj;
    
    public InvalidEmail(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.customerLoginObj = testSetup.pom.customerLoginObj();
    }
    
    @When("Customer Enter invalid email {string}")
    public void customerEnterInvalidEmail(String invalidEmail) {
        customerLoginObj.loginId(invalidEmail);
    }
    
    @Then("error message {string} should be displayed")
    public void errorMessageShouldBeDisplayed(String expectedMsg) {
        String actualErrorMessage = customerLoginObj.getErrorMessage();
        assertEquals(actualErrorMessage, expectedMsg);
    }
}
