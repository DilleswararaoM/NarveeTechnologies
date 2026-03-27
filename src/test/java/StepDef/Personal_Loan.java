package StepDef;

import static org.testng.Assert.assertEquals;

import PageObject.PersonalLoanForm;
import Utils.TestSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Personal_Loan {
    TestSetup testSetup;
    PersonalLoanForm personalLoanForm;
    public Personal_Loan(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.personalLoanForm=testSetup.pom.personalLoanForm();
    }
    @When("Customer go to personal loan page")
    public void customerGoToPersonalLoanPage() {

        personalLoanForm.getPersonalLoanBtn();
        personalLoanForm.setEmployType();
        personalLoanForm.setSalary(null);
        personalLoanForm.setYearsOfEmployment(null);
        personalLoanForm.setCompanyName(null);
        personalLoanForm.setAddress(null);
        personalLoanForm.setPinCode(null);
        personalLoanForm.setDocumentNumber(null);
        personalLoanForm.setIssueDate(null);
        personalLoanForm.setBankStatement(null);
        personalLoanForm.setAadhaar(null);
        personalLoanForm.setPANCard(null);
        personalLoanForm.setPaySlip(null);
        personalLoanForm.setOthers(null);
        personalLoanForm.getSaveAndContinue();
    }

    @Then("Submit the application")
    public void submitTheApplication() {

        personalLoanForm.setRequestLoanAmount(null);
        personalLoanForm.setTenure(null);
        personalLoanForm.setRepayableMode(null);

        personalLoanForm.setFullName(null);
        personalLoanForm.setKnownYears(null);
        personalLoanForm.setRelation();
        personalLoanForm.setMobileNo(null);
        personalLoanForm.setReferralAddress1(null);
        personalLoanForm.setReferralAddress2(null);
        personalLoanForm.clickSubmitButton();
    }

}
