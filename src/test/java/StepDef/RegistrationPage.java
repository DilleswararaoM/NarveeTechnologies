package StepDef;

import PageObject.RegistrationObj;
import Utils.ExcelReader;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.util.HashMap;

public class RegistrationPage {
    TestSetup testSetup;
    RegistrationObj registrationObj;
    UtilClass utilClass;

   //WebDriver driver;
    public RegistrationPage(TestSetup testSetup) {
        this.testSetup = testSetup;
        this.registrationObj=testSetup.pom.registrationObj();
        this.utilClass=testSetup.pom.utilclass();
    }

    @Given("User is on customer register page")
    public void userIsOnCustomerRegisterPage() {
        System.out.println("Driver value: " + testSetup.driver);

        String url = testSetup.config.prop.getProperty("registration.url");
        testSetup.driver.get(url);

    }

    @And("Click on the register")
    public void clickOnTheRegister() {

    }

    @When("Enter All the details of the customer to registration")
    public void Enter_All_the_details_of_the_customer_to_registration() throws IOException {
        String path="E:\\LMS\\Customer\\CustomerRegistration";
        HashMap<String, String> excel= ExcelReader.readExcel(path,"Sheet1",1);
        String firstName=excel.get("First Name");
        String lastName=excel.get("Last Name");
        String mobile=excel.get("Mobile Number");
        String email=excel.get("Email");
        String password=excel.get("Password");
        String confirmPassword=excel.get("Confirm Password");
        String location=excel.get("Location");
        String Occupation=excel.get("Occupation");
        String loanRequest=excel.get("Loan Request");

        registrationObj.setFirstName(firstName);
        registrationObj.setLastName(lastName);
        registrationObj.setMobile(mobile);
        registrationObj.setEmail(email);
        registrationObj.setPassword(password);
        registrationObj.setConfirmPassword(confirmPassword);
        registrationObj.setLocation(location);

        utilClass.dropdown(registrationObj.getOccupation(), Occupation);
        registrationObj.setLoanRequired(loanRequest);


    }

    @Then("click on register")
    public void clickOnRegister() {
        registrationObj.getSubmitBtn();
    }
}
