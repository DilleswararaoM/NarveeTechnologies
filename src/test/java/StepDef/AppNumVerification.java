package StepDef;

import PageObject.CustomerLoginObj;
import PageObject.PersonalLoanForm;
import Utils.TestSetup;
import Utils.UtilClass;
import Utils.WriteExcel;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AppNumVerification {
    TestSetup  testSetup;
    PersonalLoanForm personalLoanForm;
    CustomerLoginObj customerLoginObj;
    UtilClass utilClass;

    public AppNumVerification(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.personalLoanForm=testSetup.pom.personalLoanForm();
        this.utilClass=testSetup.pom.utilclass();
        this.customerLoginObj=testSetup.pom.customerLoginObj();
    }
    @Given("customer logs in to application")
    public void customerLogsIn() {

        String url = testSetup.config.prop.getProperty("customer.url");
        testSetup.driver.get(url);
        String Email="vikas@narveetech.com";
        String Pass="Lms@123$";
        customerLoginObj.loginId(Email);
        customerLoginObj.setPassword(Pass);
        utilClass.jse();
        customerLoginObj.getLoginBtn();
    }

    @When("customer applies for loan apply")
    public void customerAppliesForLoan() throws InterruptedException {

        personalLoanForm.getPersonalLoanBtn();
        utilClass.dropdown(personalLoanForm.setEmployType(),"Business");

        personalLoanForm.setSalary("4564");
        personalLoanForm.setYearsOfEmployment("5");
        personalLoanForm.setCompanyName("null");
        personalLoanForm.setAddress("403,Aditya Trade Center");
        personalLoanForm.setPinCode("654655");
        personalLoanForm.setDocumentNumber("ABCDE1234F");
        personalLoanForm.setIssueDate("01/01/2025");

        utilClass.jsFullPage();
        Thread.sleep(5000);
        personalLoanForm.setBankStatement("E:\\LMS\\EMI_details.xlsx");
        personalLoanForm.setAadhaar("E:\\LMS\\EMI_details.xlsx");
        personalLoanForm.setPANCard("E:\\LMS\\EMI_details.xlsx");
        personalLoanForm.setPaySlip("E:\\LMS\\EMI_details.xlsx");
        personalLoanForm.setOthers("E:\\LMS\\EMI_details.xlsx");

        personalLoanForm.getSaveAndContinue();

        personalLoanForm.setRequestLoanAmount("200000");
        personalLoanForm.setTenure("12");
        personalLoanForm.setRepayableMode("ACH (Automated Clearing House) ");

        personalLoanForm.setFullName("FULLNAME");
        personalLoanForm.setKnownYears("2");
        utilClass.dropdown(personalLoanForm.setRelation(),"Friend");

        personalLoanForm.setMobileNo("8954612348");
        personalLoanForm.setReferralAddress1("fgasfgasfdgh");
        personalLoanForm.setReferralAddress2("sdhfskdjf");
        personalLoanForm.getSubmitButton();
    }

    @When("loan application number is captured")
    public void loanApplicationNumberIsCaptured() {

       String appNumber= personalLoanForm.getReferenceID();

        WriteExcel.writeData("E:\\LMS\\AppNumbers","Sheet1",1,1,appNumber);

    }

    @Then("employee logs in for verification")
    public void employeeLogsIn() {

    }

    @Then("employee verifies loan application with customer application")
    public void employeeVerifiesLoanApplication() {

    }
}
