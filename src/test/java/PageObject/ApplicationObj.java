package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ApplicationObj {
    WebDriver driver;
    public ApplicationObj(WebDriver driver) {
        this.driver = driver;
    }

    By loans=By.xpath("//a[contains(text(),'Loans')]");
    By application =By.xpath("//a[contains(text(),'Applications')]");
    By search=By.cssSelector("input.search-input");
    //review
    By review=By.cssSelector("span.review-icon");
    By cibil=By.cssSelector("input#cbilScore");
    By remarks=By.cssSelector("textarea.form-control.ng-pristine.ng-invalid.ng-touched");
    By rejectBtn=By.cssSelector("button.custom-btn.reject-btn");
    By approveBtn=By.cssSelector("button.custom-btn.approve-btn");
    By checkbox=By.cssSelector("input#reviewedCheckbox");
//verification
    By statusBtn=By.cssSelector("i.fas.fa-user-check");
    //adhar
    By acceptAadhar=By.xpath("//div[@class='first-card']//input[@value='true']");
    By rejectAadhar=By.xpath("//div[@class='first-card']//input[@value='false']");
    //Pan
    By acceptPan=By.xpath("//h6[normalize-space(text())='PAN']/following::input[@type='radio' and @value='true'][1]");
    By rejectPan=By.xpath("//h6[normalize-space(text())='PAN']/following::input[@type='radio' and @value='false'][1]");
    //Payslips
    By acceptPS=By.xpath("//h6[normalize-space(text())='Payslips']/following::input[@type='radio' and @value='true'][1]");
    By rejectPS=By.xpath("//h6[normalize-space(text())='Payslips']/following::input[@type='radio' and @value='false'][1]");
    //Bank Statment
    By acceptBS=By.xpath("//h6[normalize-space(text())='Bank Statements']/following::input[@type='radio' and @value='true'][1]");
    By rejectBS=By.xpath("//h6[normalize-space(text())='Bank Statements']/following::input[@type='radio' and @value='false'][1]");

    By rejectVrify=By.cssSelector("button.btn.btn-secondary.custom-btn.me-2");
    By approveVerify=By.cssSelector("button.btn.btn-primary.custom-btn");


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

    public void setCibil(String value){
        driver.findElement(cibil).sendKeys(value);
    }
    public void setRemarks(String value){
        driver.findElement(remarks).sendKeys(value);
    }
    public WebElement getCheckbox(){
        WebElement element=driver.findElement(checkbox);
        element.click();
        return element;
    }
    public void getRejectBtn(){
        driver.findElement(rejectBtn).click();
    }
    public void getApprove(){
        driver.findElement(approveBtn).click();
    }
    public void verifyStatus()  {
        driver.findElement(statusBtn).click();
    }
    public WebElement getAcceptAadhar(){
        WebElement element=driver.findElement(acceptAadhar);
        element.click();
        return element;
    }
    public WebElement getRejectAadhar(){
       WebElement element= driver.findElement(rejectAadhar);
        element.click();
        return element;
    }
    public WebElement getAcceptPan(){
        WebElement element=driver.findElement(acceptPan);
        element.click();
        return element;
    }
    public WebElement getRejectPan(){
        WebElement element=driver.findElement(rejectPan);
        element.click();
        return element;
    }
    public WebElement getAcceptPS(){
        WebElement element=driver.findElement(acceptPS);
        element.click();
        return element;
    }
    public WebElement getRejectPS(){
       WebElement element=driver.findElement(rejectPS);
        element.click();
        return element;
    }
    public WebElement getAcceptBS(){
        WebElement element=driver.findElement(acceptBS);
        element.click();
        return element;
    }
    public WebElement getRejectBS(){
        WebElement element=driver.findElement(rejectBS);
        element.click();
        return element;
    }
    public WebElement getRejectVrify(){
        WebElement element=driver.findElement(rejectVrify);
        element.click();
        return element;
    }
    public WebElement getApproveVerify(){
        WebElement element=driver.findElement(approveVerify);
        element.click();
        return element;
    }

    //application table
    By table=By.tagName("table");
    public WebElement getTable(){
        return driver.findElement(table);
    }

    By referenceId=By.xpath("//th[contains(text(),' Reference ID ')]");
    public WebElement getReferenceId(){
        return driver.findElement(referenceId);
    }
    By createdDate=By.xpath("//th[contains(text(),' Created Date ')]");
    public WebElement getCreatedDate(){
        return driver.findElement(createdDate);
    }
    By fullNameH =By.xpath("//th[contains(text(),' Full Name ')]");
    By emailHead=By.xpath("//th[contains(text(),' Email ')]");
    By mobileNumberHead=By.xpath("//th[contains(text(),' Mobile Number ')]");
    By statusHead=By.xpath("//th[contains(text(),' Status ')]");
    By reviewHead=By.xpath("//th[text()='Review']");
    By verificationHead=By.xpath("//th[text()='Verification']");
    By pagination=By.cssSelector("div.pagination-controls span");
    By tableRows=By.tagName("tr");

    public WebElement getFullName(){
        return driver.findElement(fullNameH);
    }
    public WebElement getEmailHead(){
        return driver.findElement(emailHead);
    }
    public WebElement getMobileNumberHead(){
        return driver.findElement(mobileNumberHead);
    }
    public WebElement getStatusHead(){
        return driver.findElement(statusHead);
    }
    public WebElement getReviewHead(){
        return driver.findElement(reviewHead);
    }
    public WebElement getVerificationHead(){
        return driver.findElement(verificationHead);
    }
    public WebElement getPagination(){
        return driver.findElement(pagination);
    }
    public int getRowList(){
        List<WebElement> elements = driver.findElements(tableRows);
        return elements.size();
    }



}
