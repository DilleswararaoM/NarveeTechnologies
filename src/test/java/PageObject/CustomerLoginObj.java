package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerLoginObj {
    WebDriver driver;
    public CustomerLoginObj(WebDriver driver) {
        this.driver = driver;
    }
    By id=By.cssSelector("input#email");
    By password=By.cssSelector("input#otp");
    By errorMessage=By.cssSelector("[role='alert']");
    //By forgotPasswordBtn =By.cssSelector("a.forgot-link");
    By loginBtn=By.cssSelector("button.btn.btn-success");

    public void loginId(String email){
        driver.findElement(id).sendKeys(email);
    }
    public void setPassword(String Password){
        driver.findElement(password).sendKeys(Password);
    }
    public void setForgotPasswordBtn(){
        //driver.findElement(forgotPasswordBtn).click();
    }
    public void clickLoginBtn(){
        driver.findElement(loginBtn).click();
    }
    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }

}
