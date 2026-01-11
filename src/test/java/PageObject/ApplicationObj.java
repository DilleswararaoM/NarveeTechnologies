package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ApplicationObj {
    WebDriver driver;
    public ApplicationObj(WebDriver driver) {
        this.driver = driver;
    }

    By loans=By.xpath("//a[contains(text(),'Loans')]");
    By application =By.xpath("//a[contains(text(),'Applications')]");
    By search=By.cssSelector("input.search-input");
    By review=By.cssSelector("span.review-icon");
    By statusBtn=By.cssSelector("i.fas.fa-user-check");

    By id=By.cssSelector("input#email");
    By LoginButton=By.cssSelector("button.btn.btn-primary");
    By verifyOtp=By.xpath("//button[contains(text(),'Verify OTP')]");

    public void username(String email) {
        driver.findElement(id).sendKeys(email);
    }
    public void LoginButton() {
        driver.findElement(LoginButton).click();
    }
    public void verifyOtp() throws InterruptedException {
        Thread.sleep(20000);
        driver.findElement(verifyOtp).click();
    }



    public void getReview() {
        driver.findElement(review).click();
    }
    public void getLoans(){
        driver.findElement(loans).click();
    }
    public void getApplication(){
        driver.findElement(application).click();
    }
    public void getSearch(String id){
        driver.findElement(search).sendKeys(id);
    }
    public void verifyStatus() throws InterruptedException {
        driver.findElement(statusBtn).click();
    }
}
