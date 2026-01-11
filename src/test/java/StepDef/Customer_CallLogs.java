package StepDef;

import PageObject.Customer_callLogsObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Customer_CallLogs {
    TestSetup testSetup;
    Customer_callLogsObj customer_callLogsObj;
    UtilClass utilClass;
    public Customer_CallLogs(TestSetup testSetup) {
        this.testSetup=testSetup;
        this.customer_callLogsObj=testSetup.pom.Customer_callLogsObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @When("User go to customer call log page")
    public void userGoToCustomerCallLogPage() {
        customer_callLogsObj.getCustomerCallLogs();
    }

    @And("Add customer call log")
    public void addCustomerCallLog() {
        customer_callLogsObj.getAddCalls();
        customer_callLogsObj.setCustomerName("My name");
        utilClass.dropdown( customer_callLogsObj.getAgentName(),"Harish");
        customer_callLogsObj.setLoanACNum("2461245766");
        customer_callLogsObj.setDate("2025-12-10");
        utilClass.dropdown(customer_callLogsObj.setStatus(),"Answered");
        customer_callLogsObj.getFeedback("Feedback");
    }

    @Then("click on the call log submit button")
    public void clickOnTheCallLogSubmitButton() {
        customer_callLogsObj.setSubmit();
    }
}
