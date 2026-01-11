package StepDef;

import PageObject.CustomerLoginObj;
import Utils.TestSetup;
import Utils.UtilClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.plugin.event.TestStep;

public class CustomerLogin {
    TestSetup testSetup;
    CustomerLoginObj customerLoginObj;
    UtilClass utilClass;
    public CustomerLogin(TestSetup testSetup){
        this.testSetup =testSetup;
        this.customerLoginObj=testSetup.pom.customerLoginObj();
        this.utilClass=testSetup.pom.utilclass();
    }
    @Given("Customer is on login page")
    public void customerIsOnLoginPage() {

        String url = testSetup.config.prop.getProperty("customer.url");
        testSetup.driver.get(url);

    }

    @When("Customer Enter email and password")
    public void customerEnterEmailAndPassword() {

        String Email="vikas@narveetech.com";
        String Pass="Lms@123$";
        customerLoginObj.loginId(Email);
        customerLoginObj.setPassword(Pass);

    }

    @Then("Customer is on Home page")
    public void customerIsOnHomePage() throws InterruptedException {
        utilClass.jse();
        customerLoginObj.getLoginBtn();
        Thread.sleep(5000);
    }
}
