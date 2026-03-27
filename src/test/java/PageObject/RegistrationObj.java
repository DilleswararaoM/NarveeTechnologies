package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationObj {
    WebDriver driver;

    public RegistrationObj(WebDriver driver) {
        this.driver=driver;
    }
    By firstName=By.id("firstName");
    By lastName=By.id("lastName");
    By Mobile=By.id("mobile");
    By email=By.id("email");
    By password=By.id("password");
    By confirmPassword=By.id("cpassword");
    By location=By.id("location");
    By occupation =By.id("occupation");
    By loanRequired=By.id("loanRequired");
    By submitBtn=By.cssSelector("button[type='submit']");
    By registerLink=By.linkText("Register");

    // ...existing code...

    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    public void setFirstName(String firstname) {
        driver.findElement(firstName).sendKeys(firstname);
    }
    public void setLastName(String lastname) {
        driver.findElement(lastName).sendKeys(lastname);
    }
    public void setMobile(String mobile) {
        driver.findElement(Mobile).sendKeys(mobile);
    }
    public void setEmail(String Email) {
        driver.findElement(email).sendKeys(Email);
    }
    public void setPassword(String Password) {
        driver.findElement(password).sendKeys(Password);
    }
    public void setConfirmPassword(String ConfirmPassword) {
        driver.findElement(confirmPassword).sendKeys(ConfirmPassword);
    }
    public void setLocation(String Location) {
        driver.findElement(location).sendKeys(Location);
    }
    public WebElement getOccupation() {
        return driver.findElement(occupation);
    }
    public void setLoanRequired(String LoanRequired) {
        driver.findElement(loanRequired).sendKeys(LoanRequired);
    }
    public void clickSubmitBtn() {
         driver.findElement(submitBtn).click();
    }


}
